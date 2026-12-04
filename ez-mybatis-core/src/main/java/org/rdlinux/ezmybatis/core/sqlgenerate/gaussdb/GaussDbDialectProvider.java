package org.rdlinux.ezmybatis.core.sqlgenerate.gaussdb;

import org.rdlinux.ezmybatis.constant.DbType;
import org.rdlinux.ezmybatis.core.sqlgenerate.postgre.PostgreDialectProvider;

/**
 * GaussDB方言提供者。
 *
 * <p>当前复用 PostgreSQL 方言的 SQL 生成逻辑，并通过独立方言类型保留后续差异化扩展能力。</p>
 */
public class GaussDbDialectProvider extends PostgreDialectProvider {

    /**
     * 创建 GaussDB 方言提供者。
     */
    public GaussDbDialectProvider() {
        super();
    }

    /**
     * 获取 GaussDB 数据库类型。
     *
     * @return GaussDB 数据库类型
     */
    @Override
    public DbType getDbType() {
        return DbType.GAUSSDB;
    }

    /**
     * 判断驱动类名是否为 GaussDB JDBC 驱动。
     *
     * @param driverClassName JDBC 驱动类名
     * @return 是否为 GaussDB JDBC 驱动
     */
    @Override
    public boolean matchDriver(String driverClassName) {
        return "com.huawei.gaussdb.jdbc.Driver".equals(driverClassName);
    }
}
