package org.rdlinux.gaussdb;

import org.apache.ibatis.session.SqlSession;
import org.rdlinux.AbstractBaseTest;
import org.rdlinux.ezmybatis.constant.DbType;
import org.rdlinux.ezmybatis.constant.MapRetKeyCasePolicy;
import org.rdlinux.ezmybatis.constant.NameCasePolicy;
import org.rdlinux.ezmybatis.core.EzMybatisContent;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * GaussDB 商业版集成测试的公共基类。
 */
public class GaussDbBaseTest extends AbstractBaseTest {
    static {
        String jdbcUrl = System.getenv("GAUSSDB_TEST_URL");
        String username = System.getenv("GAUSSDB_TEST_USERNAME");
        String password = System.getenv("GAUSSDB_TEST_PASSWORD");
        if (jdbcUrl == null || jdbcUrl.isEmpty() || username == null || username.isEmpty() || password == null) {
            throw new IllegalStateException("Set GAUSSDB_TEST_URL, GAUSSDB_TEST_USERNAME and GAUSSDB_TEST_PASSWORD"
                    + " to run GaussDB integration tests");
        }
        Properties variables = new Properties();
        variables.setProperty("gaussdb.url", jdbcUrl);
        variables.setProperty("gaussdb.username", username);
        variables.setProperty("gaussdb.password", password);
        AbstractBaseTest.initSqlSessionFactory("mybatis-config-gaussdb.xml", Boolean.TRUE,
                MapRetKeyCasePolicy.HUMP, NameCasePolicy.LOWER_CASE, NameCasePolicy.LOWER_CASE, variables);
        checkTestDatabase();
    }

    /**
     * 确认方言识别结果，并防止使用其他 Schema 的表执行测试写入。
     */
    private static void checkTestDatabase() {
        if (EzMybatisContent.getDbType(sqlSessionFactory.getConfiguration()) != DbType.GAUSSDB) {
            throw new IllegalStateException("Expected the GAUSSDB dialect for the integration tests");
        }
        try (SqlSession session = sqlSessionFactory.openSession();
             Statement statement = session.getConnection().createStatement();
             ResultSet result = statement.executeQuery("SELECT CURRENT_SCHEMA()")) {
            if (!result.next() || !"ez_mybatis".equals(result.getString(1))) {
                throw new IllegalStateException("GaussDB integration tests require the dedicated ez_mybatis schema");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Cannot check GaussDB integration test schema", e);
        }
    }
}
