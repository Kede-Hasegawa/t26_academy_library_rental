package jp.co.metateam.library.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import jp.co.metateam.library.model.Account;
import jp.co.metateam.library.model.RentalManageDto;
import jp.co.metateam.library.model.Stock;
import jp.co.metateam.library.service.AccountService;
import jp.co.metateam.library.service.RentalManageService;
import jp.co.metateam.library.service.StockService;
import jp.co.metateam.library.values.RentalStatus;
import lombok.extern.log4j.Log4j2;

@Log4j2
@Controller
public class RentalManageController {

    private final AccountService accountService;
    private final StockService stockService;
    private final RentalManageService rentalManageService;

    @Autowired
    public RentalManageController(AccountService accountService, StockService stockService,
            RentalManageService rentalManageService) {
        this.accountService = accountService;
        this.stockService = stockService;
        this.rentalManageService = rentalManageService;
    }

    @GetMapping("/rental/index")
    public String index(Model model) {
        return "/rental/index";
    }

    @GetMapping("/rental/add")
    public String add(@ModelAttribute("rentalManageDto") RentalManageDto rentalManageDto, Model model) {
        List<Account> accounts = this.accountService.findAll();
        List<Stock> stockList = this.stockService.findStockAvailableAll();

        model.addAttribute("accounts", accounts);
        model.addAttribute("stockList", stockList);
        model.addAttribute("rentalStatus", RentalStatus.values());

        if (!model.containsAttribute("rentalManageDto")) {
            model.addAttribute("rentalManageDto", new RentalManageDto());
        }

        return "rental/add";
    }

    @PostMapping("/rental/add")
    public String save(@Valid @ModelAttribute("rentalManageDto") RentalManageDto rentalManageDto, BindingResult result,
            Model model) {
        try {
            if (result.hasErrors()) {
                List<Account> accounts = this.accountService.findAll();
                List<Stock> stockList = this.stockService.findStockAvailableAll();
                model.addAttribute("accounts", accounts);
                model.addAttribute("stockList", stockList);
                model.addAttribute("rentalStatus", RentalStatus.values());
                return "rental/add";
            }
            this.rentalManageService.save(rentalManageDto);
            return "redirect:/rental/index";
        } catch (Exception e) {
            log.error(e.getMessage());
            return "redirect:/rental/add";
        }
    }
}