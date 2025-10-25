package com.tianyuegao.community_forum.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseTest implements CommandLineRunner {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) {
        System.out.println("=== 开始数据库连接测试 ===");
        
        try {
            // 测试简单查询
            String result = jdbcTemplate.queryForObject("SELECT '数据库连接成功!' as message", String.class);
            System.out.println("✅ " + result);
            
            // 测试数据库版本
            String version = jdbcTemplate.queryForObject("SELECT VERSION()", String.class);
            System.out.println("✅ MySQL版本: " + version);
            
            // 测试当前数据库
            String db = jdbcTemplate.queryForObject("SELECT DATABASE()", String.class);
            System.out.println("✅ 当前数据库: " + db);
            
        } catch (Exception e) {
            System.out.println("❌ 数据库连接失败: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("=== 数据库连接测试结束 ===");
    }
}