package org.mongol.lang.siqinbilige.interceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class FontInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(
		HttpServletRequest request,
		HttpServletResponse response,
		Object handler) throws Exception {

		String fontPath = "opentype";
		String fontPathDownload = "opentype";
		String webkitCSS = "";
		String userAgent = request.getHeader("user-agent");
		if (userAgent.indexOf("Mac OS X") >= 0
				|| userAgent.indexOf("iPad") >= 0
				|| userAgent.indexOf("iPhone") >= 0
				|| userAgent.indexOf("iPod Touch") >= 0 ) {

			webkitCSS = "-webkit-text-orientation: sideways-right;";
		}

		request.setAttribute("fontPath", fontPath);
		request.setAttribute("fontPathDownload", fontPathDownload);
		request.setAttribute("webkitCSS", webkitCSS);

		request.setAttribute("version", "20191215");
		return true;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {
	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			Exception exception) throws Exception {
	}
}
