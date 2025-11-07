import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.Base64;
import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

class Portfolio {
    private String name;
    private String profession;
    private String email;
    private String phone;
    private String location;
    private String about;
    private String skills;
    private String experience;
    private String education;
    private String projects;
    private String photoPath;
    private String photoBase64;
    private String portfolioFileName;

    public void inputDetails() throws Exception {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║     PROFESSIONAL PORTFOLIO BUILDER     ║");
            System.out.println("╚════════════════════════════════════════╝\n");
            
            System.out.print("📝 Enter your full name: ");
            name = sc.nextLine().trim();

            System.out.print("💼 Enter your profession/title: ");
            profession = sc.nextLine().trim();

            System.out.print("📧 Enter your email: ");
            email = sc.nextLine().trim();

            System.out.print("📱 Enter your phone number: ");
            phone = sc.nextLine().trim();

            System.out.print("📍 Enter your location (City, Country): ");
            location = sc.nextLine().trim();

            System.out.print("✍️  Enter about yourself (brief bio): ");
            about = sc.nextLine().trim();

            System.out.print("⚡ List your key skills (comma separated): ");
            skills = sc.nextLine().trim();

            System.out.print("💡 Describe your work experience: ");
            experience = sc.nextLine().trim();

            System.out.print("🎓 Enter your education background: ");
            education = sc.nextLine().trim();

            System.out.print("🚀 Describe your top projects: ");
            projects = sc.nextLine().trim();

            // Photo upload with file chooser
            String photoChoice = "";
            while (!photoChoice.equalsIgnoreCase("Y") && !photoChoice.equalsIgnoreCase("N")) {
                System.out.println("\n📷 Would you like to add a passport-size photo?");
                System.out.print("   Press 'Y' to browse for a photo, or 'N' to skip: ");
                photoChoice = sc.nextLine().trim();
                if (photoChoice.isEmpty()) { // Handle accidental Enter key press
                    photoChoice = "N";
                    break;
                }
                if (!photoChoice.equalsIgnoreCase("Y") && !photoChoice.equalsIgnoreCase("N")) {
                    System.out.println("   ⚠️  Invalid input. Please press 'Y' or 'N'.");
                }
            }
            
            if (photoChoice.equalsIgnoreCase("Y")) {
                try {
                    System.out.println("\n   Opening file browser...");
                    JFileChooser fileChooser = new JFileChooser();
                    fileChooser.setDialogTitle("Select Your Passport Photo");
                    fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
                    
                    // Set file filter for images
                    FileNameExtensionFilter filter = new FileNameExtensionFilter(
                        "Image Files (*.jpg, *.jpeg, *.png, *.gif)", "jpg", "jpeg", "png", "gif");
                    fileChooser.setFileFilter(filter);
                    
                    int result = fileChooser.showOpenDialog(null);
                    
                    if (result == JFileChooser.APPROVE_OPTION) {
                        File selectedFile = fileChooser.getSelectedFile();
                        photoPath = selectedFile.getAbsolutePath();
                        
                        try {
                            byte[] fileContent = Files.readAllBytes(selectedFile.toPath());
                            photoBase64 = Base64.getEncoder().encodeToString(fileContent);
                            System.out.println("   ✅ Photo uploaded successfully: " + selectedFile.getName());
                        } catch (IOException e) {
                            System.out.println("   ⚠️  Could not read photo file. Continuing without photo.");
                            photoBase64 = null;
                        }
                    } else {
                        System.out.println("   ℹ️  No photo selected. Continuing without photo.");
                        photoBase64 = null;
                    }
                } catch (Exception e) {
                    System.out.println("   ⚠️  Error opening file browser. Continuing without photo.");
                    photoBase64 = null;
                }
            } else {
                System.out.println("   ℹ️  Skipping photo. Continuing without photo.");
                photoBase64 = null;
            }

            // Custom filename
            System.out.print("\n💾 Enter a name for your portfolio file (without .html): ");
            portfolioFileName = sc.nextLine().trim();
            if (portfolioFileName.isEmpty()) {
                portfolioFileName = "portfolio";
            }
            // Remove any .html extension if user added it
            portfolioFileName = portfolioFileName.replaceAll("\\.html$", "");

            if (name.isEmpty() || profession.isEmpty()) {
                throw new Exception("Name and profession cannot be empty");
            }
        } finally {
            // Keep scanner open for potential reuse
        }
    }

    private String preprocessText(String input) {
        if (input == null) return "";
        return input.replaceAll("<", "&lt;").replaceAll(">", "&gt;");
    }

    public String generateHTML() {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"en\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <title>").append(preprocessText(name)).append(" - Portfolio</title>\n");
        html.append("    <style>\n");
        html.append("        * { margin: 0; padding: 0; box-sizing: border-box; }\n");
        html.append("        body { font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; background: #f5f7fa; line-height: 1.6; color: #2d3748; }\n");
        html.append("        .container { max-width: 1000px; margin: 40px auto; background: white; box-shadow: 0 4px 6px rgba(0,0,0,0.07), 0 10px 20px rgba(0,0,0,0.06); }\n");
        html.append("        .header { background: linear-gradient(135deg, #1e3a8a 0%, #3b82f6 100%); color: white; padding: 60px 50px; position: relative; }\n");
        html.append("        .header-content { display: flex; align-items: center; gap: 40px; }\n");
        html.append("        .profile-photo { width: 150px; height: 150px; border-radius: 50%; border: 5px solid rgba(255,255,255,0.3); object-fit: cover; box-shadow: 0 8px 16px rgba(0,0,0,0.2); }\n");
        html.append("        .header-text { flex: 1; }\n");
        html.append("        .header h1 { font-size: 2.8em; margin-bottom: 10px; font-weight: 700; letter-spacing: -0.5px; }\n");
        html.append("        .header h2 { font-size: 1.4em; font-weight: 400; opacity: 0.95; color: #e0e7ff; }\n");
        html.append("        .contact-bar { background: #f8fafc; padding: 25px 50px; border-bottom: 1px solid #e2e8f0; display: flex; flex-wrap: wrap; gap: 25px; }\n");
        html.append("        .contact-item { display: flex; align-items: center; gap: 10px; color: #475569; font-size: 0.95em; }\n");
        html.append("        .contact-icon { width: 18px; height: 18px; color: #3b82f6; }\n");
        html.append("        .content { padding: 50px; }\n");
        html.append("        .section { margin-bottom: 45px; }\n");
        html.append("        .section:last-child { margin-bottom: 0; }\n");
        html.append("        .section h3 { color: #1e293b; font-size: 1.6em; margin-bottom: 20px; font-weight: 600; padding-bottom: 12px; border-bottom: 2px solid #3b82f6; display: inline-block; }\n");
        html.append("        .section p { line-height: 1.8; color: #475569; font-size: 1.05em; margin-top: 10px; }\n");
        html.append("        .skills-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(180px, 1fr)); gap: 12px; margin-top: 20px; }\n");
        html.append("        .skill-item { background: #f1f5f9; color: #1e40af; padding: 12px 18px; border-radius: 8px; text-align: center; font-weight: 500; border: 1px solid #e2e8f0; transition: all 0.3s; }\n");
        html.append("        .skill-item:hover { background: #3b82f6; color: white; transform: translateY(-2px); box-shadow: 0 4px 8px rgba(59,130,246,0.3); }\n");
        html.append("        .card { background: #f8fafc; padding: 25px; border-radius: 8px; margin-top: 15px; border-left: 4px solid #3b82f6; box-shadow: 0 1px 3px rgba(0,0,0,0.05); }\n");
        html.append("        .card p { margin: 0; }\n");
        html.append("        .footer { background: #1e293b; color: #94a3b8; text-align: center; padding: 30px; font-size: 0.9em; }\n");
        html.append("        @media (max-width: 768px) { \n");
        html.append("            .header { padding: 40px 30px; }\n");
        html.append("            .header-content { flex-direction: column; text-align: center; }\n");
        html.append("            .header h1 { font-size: 2em; }\n");
        html.append("            .contact-bar { padding: 20px 30px; flex-direction: column; gap: 12px; }\n");
        html.append("            .content { padding: 30px; }\n");
        html.append("            .skills-grid { grid-template-columns: 1fr; }\n");
        html.append("            .profile-photo { width: 120px; height: 120px; }\n");
        html.append("        }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class=\"container\">\n");
        
        // Header with photo
        html.append("        <div class=\"header\">\n");
        html.append("            <div class=\"header-content\">\n");
        
        // Photo if available
        if (photoBase64 != null && !photoBase64.isEmpty()) {
            String imageType = getImageType(photoPath);
            html.append("                <img src=\"data:image/").append(imageType).append(";base64,")
                .append(photoBase64).append("\" alt=\"Profile Photo\" class=\"profile-photo\">\n");
        }
        
        html.append("                <div class=\"header-text\">\n");
        html.append("                    <h1>").append(preprocessText(name)).append("</h1>\n");
        html.append("                    <h2>").append(preprocessText(profession)).append("</h2>\n");
        html.append("                </div>\n");
        html.append("            </div>\n");
        html.append("        </div>\n");
        
        // Contact Bar
        html.append("        <div class=\"contact-bar\">\n");
        if (!email.isEmpty()) {
            html.append("            <div class=\"contact-item\">\n");
            html.append("                <svg class=\"contact-icon\" fill=\"none\" stroke=\"currentColor\" viewBox=\"0 0 24 24\">\n");
            html.append("                    <path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z\"></path>\n");
            html.append("                </svg>\n");
            html.append("                <span>").append(preprocessText(email)).append("</span>\n");
            html.append("            </div>\n");
        }
        if (!phone.isEmpty()) {
            html.append("            <div class=\"contact-item\">\n");
            html.append("                <svg class=\"contact-icon\" fill=\"none\" stroke=\"currentColor\" viewBox=\"0 0 24 24\">\n");
            html.append("                    <path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M3 5a2 2 0 012-2h3.28a1 1 0 01.948.684l1.498 4.493a1 1 0 01-.502 1.21l-2.257 1.13a11.042 11.042 0 005.516 5.516l1.13-2.257a1 1 0 011.21-.502l4.493 1.498a1 1 0 01.684.949V19a2 2 0 01-2 2h-1C9.716 21 3 14.284 3 6V5z\"></path>\n");
            html.append("                </svg>\n");
            html.append("                <span>").append(preprocessText(phone)).append("</span>\n");
            html.append("            </div>\n");
        }
        if (!location.isEmpty()) {
            html.append("            <div class=\"contact-item\">\n");
            html.append("                <svg class=\"contact-icon\" fill=\"none\" stroke=\"currentColor\" viewBox=\"0 0 24 24\">\n");
            html.append("                    <path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z\"></path>\n");
            html.append("                    <path stroke-linecap=\"round\" stroke-linejoin=\"round\" stroke-width=\"2\" d=\"M15 11a3 3 0 11-6 0 3 3 0 016 0z\"></path>\n");
            html.append("                </svg>\n");
            html.append("                <span>").append(preprocessText(location)).append("</span>\n");
            html.append("            </div>\n");
        }
        html.append("        </div>\n");
        
        // Content
        html.append("        <div class=\"content\">\n");
        
        // About
        if (!about.isEmpty()) {
            html.append("            <div class=\"section\">\n");
            html.append("                <h3>About Me</h3>\n");
            html.append("                <p>").append(preprocessText(about)).append("</p>\n");
            html.append("            </div>\n");
        }
        
        // Skills
        if (!skills.isEmpty()) {
            html.append("            <div class=\"section\">\n");
            html.append("                <h3>Skills & Expertise</h3>\n");
            html.append("                <div class=\"skills-grid\">\n");
            String[] skillArray = skills.split(",");
            for (String skill : skillArray) {
                html.append("                    <div class=\"skill-item\">").append(preprocessText(skill.trim())).append("</div>\n");
            }
            html.append("                </div>\n");
            html.append("            </div>\n");
        }
        
        // Experience
        if (!experience.isEmpty()) {
            html.append("            <div class=\"section\">\n");
            html.append("                <h3>Work Experience</h3>\n");
            html.append("                <div class=\"card\">\n");
            html.append("                    <p>").append(preprocessText(experience)).append("</p>\n");
            html.append("                </div>\n");
            html.append("            </div>\n");
        }
        
        // Education
        if (!education.isEmpty()) {
            html.append("            <div class=\"section\">\n");
            html.append("                <h3>Education</h3>\n");
            html.append("                <div class=\"card\">\n");
            html.append("                    <p>").append(preprocessText(education)).append("</p>\n");
            html.append("                </div>\n");
            html.append("            </div>\n");
        }
        
        // Projects
        if (!projects.isEmpty()) {
            html.append("            <div class=\"section\">\n");
            html.append("                <h3>Featured Projects</h3>\n");
            html.append("                <div class=\"card\">\n");
            html.append("                    <p>").append(preprocessText(projects)).append("</p>\n");
            html.append("                </div>\n");
            html.append("            </div>\n");
        }
        
        html.append("        </div>\n");
        
        // Footer
        html.append("        <div class=\"footer\">\n");
        html.append("            <p>&copy; 2025 ").append(preprocessText(name)).append(". All rights reserved.</p>\n");
        html.append("        </div>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        return html.toString();
    }

    private String getImageType(String filePath) {
        if (filePath == null) return "jpeg";
        String lower = filePath.toLowerCase();
        if (lower.endsWith(".png")) return "png";
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) return "jpeg";
        if (lower.endsWith(".gif")) return "gif";
        if (lower.endsWith(".webp")) return "webp";
        return "jpeg"; // default
    }

    public String getPortfolioFileName() {
        return portfolioFileName + ".html";
    }

    public void saveToFile(String filename, String content) throws IOException {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(content);
        }
    }
}

class SimpleHttpServer {
    private HttpServer server;
    private int port;

    public SimpleHttpServer(int port) {
        this.port = port;
    }

    public void start(String htmlFile) throws IOException {
        server = HttpServer.create(new InetSocketAddress(port), 0);
        
        server.createContext("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                byte[] response;
                String contentType = "text/html";
                
                try {
                    response = Files.readAllBytes(Paths.get(htmlFile));
                } catch (IOException e) {
                    String errorHtml = "<html><body><h1>Error: Portfolio file not found</h1></body></html>";
                    response = errorHtml.getBytes();
                }
                
                exchange.getResponseHeaders().set("Content-Type", contentType);
                exchange.sendResponseHeaders(200, response.length);
                OutputStream os = exchange.getResponseBody();
                os.write(response);
                os.close();
            }
        });
        
        server.setExecutor(null);
        server.start();
        System.out.println("\n✅ Server started successfully!");
        System.out.println("🌐 Portfolio is live at: http://localhost:" + port);
        System.out.println("📱 Press Ctrl+C to stop the server\n");
    }

    public void stop() {
        if (server != null) {
            server.stop(0);
        }
    }
}

public class sampleee {
    public static void main(String[] args) {
        Portfolio portfolio = new Portfolio();
        SimpleHttpServer server = new SimpleHttpServer(8080);
        
        try {
            // Get user input
            portfolio.inputDetails();
            
            // Generate HTML
            String htmlContent = portfolio.generateHTML();
            String fileName = portfolio.getPortfolioFileName();
            portfolio.saveToFile(fileName, htmlContent);
            
            System.out.println("\n✅ Portfolio HTML created successfully: " + fileName);
            System.out.println("🚀 Starting web server...\n");
            
            // Start server
            server.start(fileName);
            
            // Keep server running
            System.out.println("Server is running. Press Enter to stop...");
            new Scanner(System.in).nextLine();
            
            server.stop();
            System.out.println("\n👋 Server stopped. Goodbye!");
            
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}