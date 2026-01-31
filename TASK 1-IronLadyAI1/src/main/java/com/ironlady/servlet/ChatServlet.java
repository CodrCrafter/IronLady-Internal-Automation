package com.ironlady.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/chat")
public class ChatServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userMessage = request.getParameter("message");
        String reply = getResponse(userMessage);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();
        out.print("{\"reply\":\"" + escapeJson(reply) + "\"}");
        out.flush();
    }

    private String getResponse(String message) {
        
        if (message == null || message.trim().isEmpty()) {
            return "👋 Hello! I'm Iron Lady AI. I can help you with programs, career guidance, and leadership development. What would you like to know? 😊";
        }
        
        String msg = message.toLowerCase().trim();
        
        // ===== GREETINGS =====
        if (msg.matches("^(hi|hello|hey|good morning|good afternoon|good evening).*") || 
            msg.equals("hi") || msg.equals("hello") || msg.equals("hey")) {
            return "👋 **Welcome to Iron Lady!**\n\n" +
                   "I'm here to help women grow professionally! 🌟\n\n" +
                   "✨ **Quick Topics:**\n" +
                   "• 📚 Programs & Courses\n" +
                   "• 💼 Career Support\n" +
                   "• 👑 Leadership Skills\n" +
                   "• 🤝 Networking\n" +
                   "• 🏆 Success Stories\n\n" +
                   "What would you like to explore?";
        }
        
        // ===== THANK YOU =====
        if (msg.contains("thank") || msg.contains("thanks")) {
            return "😊 **You're welcome!**\n\n" +
                   "Glad I could help! Is there anything else you'd like to know?";
        }
        
        // ===== FOUNDER =====
        if (msg.contains("founder") || msg.contains("who started") || msg.contains("who created")) {
            return "👩‍💼 **Founder:** Sarah Johnson\n\n" +
                   "• 🎓 MBA from Harvard\n" +
                   "• 💼 Ex-Google & Microsoft Director\n" +
                   "• 🎤 TEDx Speaker\n" +
                   "• 🚀 Founded in 2018\n\n" +
                   "**Vision:** Create a lifelong community where women support each other's growth!";
        }
        
        // ===== MISSION / VISION =====
        if (msg.contains("mission") || msg.contains("vision") || msg.contains("purpose")) {
            return "🌟 **Our Mission & Vision**\n\n" +
                   "🎯 **Mission:** Empower women to achieve leadership excellence\n\n" +
                   "✨ **Vision:** Women leading equally in every sector\n\n" +
                   "💖 **Core Values:**\n" +
                   "• Empowerment through education\n" +
                   "• Community-driven support\n" +
                   "• Inclusive development\n" +
                   "• Real-world impact";
        }
        
        // ===== WEBSITE & CONTACT =====
        if (msg.contains("website") || msg.contains("site") || msg.contains("link")) {
            return "🌐 **Connect with Us**\n\n" +
                   "🔗 **Website:** ironlady.org\n" +
                   "📧 **Email:** info@ironlady.org\n" +
                   "📞 **Phone:** +1 (800) 555-IRON\n\n" +
                   "🕐 **Hours:** Mon-Fri, 9 AM - 6 PM EST";
        }
        
        // ===== SOCIAL MEDIA =====
        if (msg.contains("social") || msg.contains("instagram") || msg.contains("linkedin")) {
            return "📱 **Follow Us**\n\n" +
                   "💼 LinkedIn: /company/ironlady\n" +
                   "📸 Instagram: @ironlady\n" +
                   "🐦 Twitter: @ironlady_ai\n" +
                   "▶️ YouTube: /c/ironlady";
        }
        
        // ===== SUCCESS STORIES =====
        if (msg.contains("succes") || msg.contains("success") || msg.contains("story") || msg.contains("alumni")) {
            return "🏆 **Success Stories**\n\n" +
                   "📊 **Our Impact:**\n" +
                   "• ✅ 72% got promotions within 1 year\n" +
                   "• ✅ 85% increased confidence\n" +
                   "• ✅ 40% salary increase (2 years)\n" +
                   "• ✅ 5,000+ women supported\n\n" +
                   "✨ **Featured Alumni:**\n" +
                   "• Maria → Director at Google\n" +
                   "• Sarah → VP at JP Morgan\n" +
                   "• Lisa → Entrepreneur ($2M funding)";
        }
        
        // ===== PROGRAMS ===== (Moved BEFORE career)
        if (msg.contains("program") || msg.contains("course") || msg.contains("training")) {
            return "📚 **Our Programs**\n\n" +
                   "1️⃣ **Emerging Leaders** (0-5 yrs)\n" +
                   "   ⏰ 3 months | 💰 $1,500\n" +
                   "   📱 80% online\n\n" +
                   "2️⃣ **Mid-Career Accelerator** (5-10 yrs)\n" +
                   "   ⏰ 4 months | 💰 $2,500\n" +
                   "   🔄 Hybrid format\n\n" +
                   "3️⃣ **Executive Leadership** (10+ yrs)\n" +
                   "   ⏰ 6 months | 💰 $5,000\n" +
                   "   👥 Executive coaching\n\n" +
                   "All include mentorship & community!";
        }
        
        // ===== NETWORKING ===== (Before career)
        if (msg.contains("network") || msg.contains("connect") || msg.contains("community")) {
            return "🤝 **Networking & Community**\n\n" +
                   "🌍 **5,000+ women across 30+ countries**\n\n" +
                   "📅 **Monthly Events:**\n" +
                   "• Virtual mixers\n" +
                   "• Industry roundtables\n" +
                   "• Skill workshops\n\n" +
                   "🎉 **Annual Events:**\n" +
                   "• Leadership Summit (May)\n" +
                   "• Career Fair (Oct)\n" +
                   "• Alumni Reunion (Dec)";
        }
        
        // ===== CAREER SUPPORT =====
        if (msg.contains("career") || msg.contains("job") || msg.contains("opportunity")) {
            return "🚀 **Career Support**\n\n" +
                   "👥 **Coaching:**\n" +
                   "• 1:1 mentor sessions\n" +
                   "• Career path planning\n\n" +
                   "💪 **Skill Development:**\n" +
                   "• Negotiation workshops\n" +
                   "• Interview preparation\n\n" +
                   "💼 **Job Opportunities:**\n" +
                   "• Exclusive job board\n" +
                   "• Direct referrals\n\n" +
                   "🎯 **Result:** 72% get promotions!";
        }
        
        // ===== MENTORSHIP =====
        if (msg.contains("mentor") || msg.contains("coach") || msg.contains("guidance")) {
            return "👥 **Mentorship Program**\n\n" +
                   "⏰ **6-month program**\n" +
                   "💻 **Bi-weekly virtual sessions**\n" +
                   "🏢 **Fortune 500 mentors**\n\n" +
                   "🎯 **Areas:**\n" +
                   "• Tech & Engineering\n" +
                   "• Finance & Banking\n" +
                   "• Healthcare\n" +
                   "• Entrepreneurship";
        }
        
        // ===== LEADERSHIP SKILLS =====
        if (msg.contains("leadership") || msg.contains("leader") || msg.contains("manage")) {
            return "👑 **Leadership Skills**\n\n" +
                   "✨ **Core Skills:**\n" +
                   "• Strategic thinking\n" +
                   "• Communication\n" +
                   "• Team building\n" +
                   "• Negotiation\n\n" +
                   "🚀 **Advanced Skills:**\n" +
                   "• Executive presence\n" +
                   "• Change management\n" +
                   "• Crisis leadership\n\n" +
                   "👩 **Women-Specific:**\n" +
                   "• Overcoming bias\n" +
                   "• Work-life balance\n" +
                   "• Personal branding";
        }
        
        // ===== ONLINE/OFFLINE =====
        if (msg.contains("online") || msg.contains("offline") || msg.contains("format")) {
            return "💻 **Program Format**\n\n" +
                   "🔄 **Hybrid Model:**\n" +
                   "• 80% online (flexible)\n" +
                   "• 20% in-person (optional)\n\n" +
                   "🎥 **Online Features:**\n" +
                   "• Live workshops\n" +
                   "• Recorded sessions\n" +
                   "• Mobile app\n\n" +
                   "🤝 **In-Person:**\n" +
                   "• Networking events\n" +
                   "• Local meetups";
        }
        
        // ===== ENROLLMENT =====
        if (msg.contains("enroll") || msg.contains("join") || msg.contains("apply")) {
            return "📝 **How to Join**\n\n" +
                   "1️⃣ Choose program\n" +
                   "2️⃣ Online application\n" +
                   "3️⃣ Consultation call\n" +
                   "4️⃣ Admission decision\n" +
                   "5️⃣ Payment & onboarding\n\n" +
                   "✅ **Requirements:**\n" +
                   "• 2+ years experience\n" +
                   "• Leadership aspirations\n" +
                   "• 4-6 hours weekly";
        }
        
        // ===== PRICING =====
        if (msg.contains("cost") || msg.contains("price") || msg.contains("fee") || msg.contains("how much")) {
            return "💰 **Investment**\n\n" +
                   "• Emerging: $1,500\n" +
                   "• Mid-Career: $2,500\n" +
                   "• Executive: $5,000\n\n" +
                   "💳 **Payment Options:**\n" +
                   "✅ Monthly installments\n" +
                   "✅ Scholarships available\n" +
                   "✅ Corporate sponsorship";
        }
        
        // ===== FAQ =====
        if (msg.contains("faq") || msg.contains("frequently asked") || msg.contains("help")) {
            return "❓ **Quick FAQs**\n\n" +
                   "1. Which program for me?\n   → Based on experience level\n\n" +
                   "2. Time commitment?\n   → 4-6 hours/week\n\n" +
                   "3. Online or offline?\n   → Mostly online + optional events\n\n" +
                   "4. Cost?\n   → $1,500-$5,000\n\n" +
                   "5. Mentorship included?\n   → Yes, 6 months\n\n" +
                   "Need more details on any?";
        }
        
        // ===== TARGET AUDIENCE =====
        if (msg.contains("who is it for") || msg.contains("target") || msg.contains("audience")) {
            return "👩‍💼 **For Women Professionals**\n\n" +
                   "🎯 **Career Stages:**\n" +
                   "• Early career (0-5 yrs)\n" +
                   "• Mid-career (5-15 yrs)\n" +
                   "• Executives (15+ yrs)\n\n" +
                   "💼 **Backgrounds:**\n" +
                   "• Corporate professionals\n" +
                   "• Entrepreneurs\n" +
                   "• Career changers\n" +
                   "• Returning professionals";
        }
        
        // ===== DURATION =====
        if (msg.contains("duration") || msg.contains("how long") || msg.contains("time")) {
            return "⏰ **Program Length**\n\n" +
                   "• Emerging: 3 months\n" +
                   "• Mid-Career: 4 months\n" +
                   "• Executive: 6 months\n\n" +
                   "📅 **Weekly:** 4-6 hours\n" +
                   "🔄 **Flexible schedule**\n" +
                   "📱 **Mobile-friendly**";
        }
        
        // ===== DEFAULT =====
        return "🌟 **Let me help you!**\n\n" +
               "You can ask about:\n" +
               "• 👩‍💼 Founder & mission\n" +
               "• 📚 Programs & courses\n" +
               "• 🚀 Career support\n" +
               "• 👑 Leadership skills\n" +
               "• 🤝 Networking\n" +
               "• 🏆 Success stories\n" +
               "• 💰 Pricing\n" +
               "• ❓ FAQs\n\n" +
               "What interests you most?";
    }
    private String escapeJson(String text) {
        return text.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "")
                   .replace("\t", "\\t");
    }
}