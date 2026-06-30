/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import model.Course;
import dao.CourseDAO;

public class CourseController {
    private CourseDAO courseDAO = new CourseDAO();
    private Object controller;
    
    public RES create(Course c) {
        if (c.getCode().isEmpty()) return new RES("Kode harus diisi!", 0);
        int hasil = courseDAO.create(c);
        return (hasil > 0) ? new RES("Berhasil", 1) : new RES("Gagal", 0);
    }
    
public RES update(Course c, String kodeLama) {
    
    if (c.getCode().isEmpty() || c.getCourseName().isEmpty()) {
        return new RES("Kode dan Nama Matakuliah tidak boleh kosong!", 0);
    }
    int hasil = courseDAO.update(c, kodeLama);

    if (hasil > 0) {
        return new RES("Mantap! Data berhasil diupdate", 1);
    } else {
        return new RES("Gagal update data, cuy!", 0);
    }
    }
public controller.RES delete(String code) {
    controller.RES res = new controller.RES();
    CourseDAO dao = new CourseDAO(); 
    
    int hasil = dao.delete(code); 
    
    if (hasil > 0) {
        res.msg = "Data berhasil dihapus!";
        res.code = 200;
    } else {
        res.msg = "Gagal menghapus data!";
        res.code = 500;
    }
    return res;
}

public java.util.List<model.Course> getCoursePagination(int halaman, int batas) {
    return courseDAO.getCoursePagination(halaman, batas);
    }
public java.util.List<model.Course> cariCourse(String keyword) {
    return courseDAO.cariCourse(keyword);
    }
}