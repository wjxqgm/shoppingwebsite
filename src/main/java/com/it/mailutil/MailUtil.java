package com.it.mailutil;

import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import javax.mail.internet.MimeMessage;
import java.io.File;
import java.util.Map;
import java.util.Set;
@Component
public class MailUtil {

    private static JavaMailSenderImpl javaMailSender;

    private static final String SENDER = "250739730@qq.com";
    //
    static {
        javaMailSender = new JavaMailSenderImpl();
        javaMailSender.setHost("smtp.qq.com");// 链接服务器
//        javaMailSender.setPort(25);// 默认使用25端口发送
        javaMailSender.setUsername("250739730@qq.com");// 邮箱账号
        javaMailSender.setPassword("irtxpoqjwrhmbjag");// 授权码
        javaMailSender.setDefaultEncoding("UTF-8");
//        javaMailSender.setProtocol("smtp");
//        Properties properties = new Properties();
//        properties.setProperty("mail.debug", "true");// 启用调试
//        properties.setProperty("mail.smtp.timeout", "1000");// 设置链接超时
//        设置通过ssl协议使用465端口发送、使用默认端口（25）时下面三行不需要
//        properties.setProperty("mail.smtp.auth", "true");// 开启认证
//        properties.setProperty("mail.smtp.socketFactory.port", "465");// 设置ssl端口
//        properties.setProperty("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");

//        javaMailSender.setJavaMailProperties(properties);
    }

    public static void main(String[] args) throws Exception {
        sendSimpleMail(new String[]{"1225272681@qq.com"}, "邮件主题", "邮件内容", false);
    }

    /**
     * 发送普通邮件
     *
     * @param to 收件人
     * @param subject 主题
     * @param text 正文
     * @param isHtml 正文是否为html格式
     */
    public static void sendSimpleMail(String[] to, String subject, String text, boolean isHtml) throws Exception {
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setFrom(SENDER, "通知");
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(text, isHtml);
        javaMailSender.send(message);
    }

    /**
     * 发送带附件邮件
     *
     * @param to 收件人
     * @param subject 主题
     * @param text 正文
     * @param files 附件
     */
    public static void sendAttachmentMail(String[] to, String subject, String text, Map<String, File> files) throws Exception {
        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setFrom(SENDER, "通知");
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(text);
        Set<Map.Entry<String, File>> fileSet = files.entrySet();
        for (Map.Entry f : fileSet) {
            helper.addAttachment((String) f.getKey(), (File) f.getValue());
        }
        javaMailSender.send(message);
    }
}