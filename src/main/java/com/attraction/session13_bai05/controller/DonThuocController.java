package com.attraction.session13_bai05.controller;

import com.attraction.session13_bai05.dto.DonThuocForm;
import com.attraction.session13_bai05.service.DonThuocService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/don-thuoc")
public class DonThuocController {

    private final DonThuocService donThuocService;

    public DonThuocController(DonThuocService donThuocService) {
        this.donThuocService = donThuocService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("danhSachDonThuoc", donThuocService.findAll());
        return "donthuoc-list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        DonThuocForm form = new DonThuocForm();
        form.setNgayKeDon(LocalDate.now());
        model.addAttribute("donThuocForm", form);
        appendSelectData(model);
        return "donthuoc-form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("donThuocForm") DonThuocForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            appendSelectData(model);
            return "donthuoc-form";
        }

        try {
            donThuocService.create(form);
            redirectAttributes.addFlashAttribute("successMessage", "Thêm đơn thuốc thành công");
            return "redirect:/don-thuoc";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            appendSelectData(model);
            return "donthuoc-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("donThuocForm", donThuocService.findFormById(id));
            appendSelectData(model);
            return "donthuoc-form";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/don-thuoc";
        }
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("donThuocForm") DonThuocForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            appendSelectData(model);
            return "donthuoc-form";
        }

        try {
            donThuocService.update(id, form);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật đơn thuốc thành công");
            return "redirect:/don-thuoc";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            appendSelectData(model);
            return "donthuoc-form";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        donThuocService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa đơn thuốc");
        return "redirect:/don-thuoc";
    }

    @GetMapping("/search")
    public String search(@RequestParam(name = "maBenhNhan", required = false) String maBenhNhan, Model model) {
        model.addAttribute("tuKhoa", maBenhNhan == null ? "" : maBenhNhan);
        model.addAttribute("ketQua", donThuocService.searchByMaBenhNhan(maBenhNhan));
        return "donthuoc-search";
    }

    private void appendSelectData(Model model) {
        model.addAttribute("danhSachBenhNhan", donThuocService.findAllBenhNhan());
        model.addAttribute("danhSachThuoc", donThuocService.findAllThuoc());
    }
}

