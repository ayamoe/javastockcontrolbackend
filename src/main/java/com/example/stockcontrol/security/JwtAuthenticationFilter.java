    package com.example.stockcontrol.security;

    import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
    import org.springframework.security.core.context.SecurityContextHolder;
    import org.springframework.security.core.userdetails.UserDetails;
    import org.springframework.security.core.userdetails.UserDetailsService;
    import org.springframework.stereotype.Component;
    import org.springframework.web.filter.OncePerRequestFilter;

    import jakarta.servlet.FilterChain;
    import jakarta.servlet.ServletException;
    import jakarta.servlet.http.HttpServletRequest;
    import jakarta.servlet.http.HttpServletResponse;
    @Component 
    public class JwtAuthenticationFilter extends OncePerRequestFilter {
        private final JwtService jwtService;
        private final UserDetailsService userDetailsService;
    
        public JwtAuthenticationFilter(JwtService jwtService,UserDetailsService userDetailsService){
            this.jwtService=jwtService;
            this.userDetailsService=userDetailsService;
        }
        @Override 
        public void doFilterInternal(HttpServletRequest request,HttpServletResponse response,FilterChain filterChain) throws ServletException,java.io.IOException{
            String authHeader=request.getHeader("Authorization");
            if(authHeader== null || !authHeader.startsWith("Bearer ")){
                filterChain.doFilter(request, response);
                return ;
            }
            String jwt=authHeader.substring(7);
            String username=jwtService.extractUsername(jwt);
            UserDetails userDetails=     userDetailsService.loadUserByUsername(username);
            if(SecurityContextHolder.getContext().getAuthentication()==null){
                UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
            filterChain.doFilter(request, response);
        }

    }
