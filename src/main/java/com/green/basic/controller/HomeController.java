package com.green.basic.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.green.basic.vo.DataVo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class HomeController {

	
	@RequestMapping("/")
	public String home() {
		return "home";// /WEB-INF/views/ + home+ .jsp  (application.properties)
	}
	
	@RequestMapping("/test") 
	@ResponseBody
	public String test() {
		return "<h2>Hello</h2>";
	}
	
	//"/temp?a=hello&b=123"
	// get방식으로 데이터가 왔다 받는 방법은?
	
	
	
	//a,b가 왔는지 보고 출력하겠다. 
	@RequestMapping("/temp")
	
	/*
	public String temp(@RequestParam("a") String a, @RequestParam("b")int b) {
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";	
	}*/
	
	//RequestParam 안쓰고 (설정 따로 해야함)
	public String temp(String a, int b) {
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";	}
	
	
	
	
	//"/temp1?a=hello&b=123"
	// a=hello&b=123 : parameter : QueryString
	//a,b가 왔는지 보고 출력하겠다. 
	// @RequestMapping은 get + post 둘 다 받을 수 있다.
	@RequestMapping("/temp1") 
	public String temp1(
			HttpServletRequest  request,
			HttpServletResponse response
			) {
	    String a = request.getParameter("a");
	    int    b = Integer.parseInt(request.getParameter("b"));
	
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
}
	//"/temp2?a=hello&b=123"
	@GetMapping("/temp2")
	//Map은 반드시 @RequestParam이 필요하다.
	public String temp2 (
			@RequestParam Map<String, String> map 
			) {
		System.out.println("map:" + map);
		String a = map.get("a");
		int    b = Integer.parseInt(map.get("b"));
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
		
	}
	
	
	//"/temp3?a=hello&b=123"
	@GetMapping("/temp3")
	public String temp3(
			@RequestParam("a") String v1,
			@RequestParam("b") int    v2) {
		System.out.println("a=" + v1);
		System.out.println("b=" + (v2 + 3));
		return "none";
		
	}
	
	
	//"/temp4?a=hello&b=123"
	// 여러개의 데이터를 하나씩 받지않고 DataVo를 통해
    // 한꺼번에 담아서 받는 방식 (예: 회원가입, 게시판 글쓰기)
	@GetMapping("/temp4")
	public String temp4(DataVo vo) {
		
		String a = vo.getA();
		int    b = vo.getB();
		
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
		
	}	
	
	//--------------------------------------------
    // 값을 넘겨주는 방법 
	// Model 객체를 사용
	//jsp에 넘겨줄 데이터를 Model에 담아서 전달 
	
	//"/temp5?a=hello&b=123"
	@RequestMapping("/temp5")
	public String temp5(
			String a, int b, Model model) {
		//, Model model : 넘겨주기 위한 객체
		// 미리 생성된 스프링 컨테이너에 들어있기 때문에 new model 할필요가 없음
		
		System.out.println("a=" + a);
		System.out.println("b=" + b);
		
		model.addAttribute("a",a);
		model.addAttribute("b",b);
		model.addAttribute("c","이것도 넘어가나");
		
		return "reqdata"; //request.jsp
	}
	
	
	//"/temp6?a=hello&b=123"
		@RequestMapping("/temp6")
		public String temp6(
				DataVo vo, Model model) {
			
			System.out.println("a=" + vo.getA());
			System.out.println("b=" + vo.getB());
			
			model.addAttribute("a",vo.getA());
			model.addAttribute("b",vo.getB());
			model.addAttribute("c","이것도 넘어가나");
			
			return "reqdata"; //request.jsp
			
		}
	
		// "/temp7?a=hello&b=123"
		@RequestMapping("/temp7")
		public String temp7(@ModelAttribute("attrName") DataVo vo, Model model) {

			System.out.println("a=" + vo.getA());
			System.out.println("b=" + vo.getB());

			model.addAttribute("a", vo.getA());
			model.addAttribute("b", vo.getB());
			model.addAttribute("c", "이것도 넘어가나");

			return "nonemodel";
		}
					
	// /temp8/hello/123		
	//PathVariable : 경로에 데이터를 저장하는 방식: get 방식의 하나
    // 주소줄에 data를 담는것은 모두 get방식
		
	@RequestMapping("/temp8/{a}/{b}")
	public String temp8(
			@PathVariable("a") String a,
			@PathVariable("b") int    b
			) {
		//@PathVariable("a") 생략하면 에러발생
		
		System.out.println("a=" + a);
		System.out.println("b=" + (b + 3));
		return "none";
	}
	
	// /temp9/hello/123	
	@RequestMapping("/temp9/{a}/{b}")
	public String temp9(
			DataVo vo
			) {
		//@PathVariable("a") 생략 가능
		
		System.out.println("a=" + vo.getA());
		System.out.println("b=" + (vo.getB() + 3));
		return "none";	}		
					
		// /temp10/hello/123	
	@RequestMapping("/temp10/{a}/{b}")
		public String temp10(
				@ModelAttribute("vo") DataVo vo,
				Model                        model
				) {
		
			
			System.out.println("a=" + vo.getA());
			System.out.println("b=" + vo.getB());
			return "nonemodel";	
			
			//?주소로 들어온게 아니기때문에 param을 쓸 수 없음
					
	}
	
}
