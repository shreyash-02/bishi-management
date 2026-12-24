//package in.bishiManagement.bishiGroup.config;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.context.annotation.Profile;
//import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
//import org.springframework.security.oauth2.jwt.JwsHeader;
//import org.springframework.security.oauth2.jwt.JwtClaimsSet;
//import org.springframework.security.oauth2.jwt.JwtEncoder;
//import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.time.Instant;
//import java.util.Map;
//
//@Profile("dev")
//@RestController
//@RequestMapping("/dev")
//@RequiredArgsConstructor
//public class DevTokenController {
//    private final JwtEncoder jwtEncoder;
//
//    @GetMapping("/token")
//    public Map<String, String> token(@RequestParam(defaultValue = "ADMIN") String role) {
//        Instant now = Instant.now();
//        JwtClaimsSet claims = JwtClaimsSet.builder()
//                .subject("test@bishi.com")
//                .issuedAt(now)
//                .expiresAt(now.plusSeconds(86400))
//                .claim("userId", 1)
//                .claim("role", role)
//                .build();
//        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
//        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
//        return Map.of("token", token);
//    }
//}
