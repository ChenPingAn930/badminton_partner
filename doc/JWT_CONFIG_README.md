# JWT配置说明

## 配置文件位置
- **默认配置**: `badminton-common-core/src/main/resources/application-jwt.yml`
- **各服务引用**: 通过 `spring.profiles.include: jwt` 引入

## 配置项说明

```yaml
jwt:
  # JWT签名密钥 (HS512算法需要至少512位)
  secret: ${JWT_SECRET:default-secret-key}
  
  # Token过期时间 (毫秒)
  expiration: ${JWT_EXPIRATION:86400000}
```

## 环境变量覆盖

### 开发环境
使用默认值即可,无需额外配置。

### 生产环境
通过环境变量覆盖:

```bash
# Linux/Mac
export JWT_SECRET=your-production-secret-key-at-least-64-characters-long
export JWT_EXPIRATION=3600000

# Windows PowerShell
$env:JWT_SECRET="your-production-secret-key-at-least-64-characters-long"
$env:JWT_EXPIRATION=3600000
```

### Docker环境
```dockerfile
ENV JWT_SECRET=your-production-secret-key
ENV JWT_EXPIRATION=3600000
```

### Kubernetes环境
```yaml
env:
  - name: JWT_SECRET
    valueFrom:
      secretKeyRef:
        name: jwt-secret
        key: secret
  - name: JWT_EXPIRATION
    value: "3600000"
```

## 后续迁移到网关

当引入API Gateway后:
1. JWT验证将移至Gateway层
2. Gateway解析JWT后将用户信息放入Header
3. 下游服务从Header获取用户信息,不再需要JWT配置
4. 可以删除各服务的 `spring.profiles.include: jwt` 配置

## 安全建议

1. **密钥长度**: HS512算法要求密钥至少512位(64字节)
2. **密钥生成**: 使用随机字符串生成器
3. **密钥管理**: 生产环境使用密钥管理服务(如Vault、AWS Secrets Manager)
4. **定期轮换**: 建议每3-6个月更换一次密钥

## 示例密钥生成

```java
// Java生成随机密钥
import java.security.SecureRandom;
import java.util.Base64;

SecureRandom random = new SecureRandom();
byte[] key = new byte[64]; // 512位
random.nextBytes(key);
String secretKey = Base64.getEncoder().encodeToString(key);
System.out.println(secretKey);
```
