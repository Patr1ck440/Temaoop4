package ro.emanuel.controller;

import java.sql.SQLException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import ro.emanuel.dao.DulapDAO;
import ro.emanuel.pojo.Dulap;

@Controller
public class DulapController {
	
	@GetMapping("/dulap")
	public ModelAndView detaliiMasa(int id) throws ClassNotFoundException, SQLException {
		ModelMap map = new ModelMap();
		Dulap dbdulap = DulapDAO.getDulapById(id);
		
		if(dbdulap != null) {
			map.put( "dulap" , dbdulap );
			return new ModelAndView("dulap", map);
		}
		
		map.put("errMsg", "Dulap cu id " + id + " nu a fost gasita");
		
		
		return new ModelAndView("error", map);
	}
	
	
	
	}
