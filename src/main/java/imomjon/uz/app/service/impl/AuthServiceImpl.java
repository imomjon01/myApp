package imomjon.uz.app.service.impl;

import imomjon.uz.app.component.UserMapper;
import imomjon.uz.app.modules.dtos.req.LoginReq;
import imomjon.uz.app.modules.dtos.req.RegisterReq;
import imomjon.uz.app.modules.dtos.req.UserReq;
import imomjon.uz.app.modules.dtos.res.LoginRes;
import imomjon.uz.app.modules.dtos.res.UserRes;
import imomjon.uz.app.modules.entity.User;
import imomjon.uz.app.modules.repo.UserRepository;
import imomjon.uz.app.security.JwtService;
import imomjon.uz.app.service.interfaces.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public LoginRes login(LoginReq loginReq) {
        User user = userRepository.findByPhoneNumber(loginReq.getPhoneNumber());
        if (user == null) {
            throw new UsernameNotFoundException("Username not found");
        } else if (!user.getActive()) {
            throw new UsernameNotFoundException("Username not found");
        }
        var auth = new UsernamePasswordAuthenticationToken(
                loginReq.getPhoneNumber(),
                loginReq.getPassword()
        );
        authenticationManager.authenticate(auth);
        String token = jwtService.generateToken(loginReq.getPhoneNumber());
        return userMapper.toUserRes(token, user);
    }

    @Override
    public void register(RegisterReq registerReq) {

    }

    @Override
    public UserRes updateUser(UserReq userReq, MultipartFile file) {
        return null;
    }
}
