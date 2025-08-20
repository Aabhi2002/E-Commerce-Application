package com.example.ecom_proj.service;

import com.example.ecom_proj.model.Product;
import com.example.ecom_proj.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

 @Autowired
 private ProductRepo repo;
    public List<Product> getAllproduct() {

    return repo.findAll();
    }

    public void addprod(Product prod)
    {
        repo.save(prod);
    }

    public Product getProdById(int prodId)
    {
         return repo.findById(prodId).orElse(null);
    }

    public Product addProduct(Product product , MultipartFile imageFile) throws IOException {
        //iamge k  lite
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());

       return  repo.save(product);
    }


    public Product UpdateProd(int prodId, Product product, MultipartFile imageFile) throws IOException {
        //apne pass image ka data nahi hai

//        product.setImageData(imageFile.getBytes());
//        product.setImageName(imageFile.getOriginalFilename());
//        product.setImageType(imageFile.getContentType());
//
//        return repo.save(product);

        Product existingProduct = repo.findById(prodId).orElse(null);

        if (existingProduct != null) {
            existingProduct.setName(product.getName());
            existingProduct.setDescription(product.getDescription());
            existingProduct.setPrice(product.getPrice());

            if (imageFile != null && !imageFile.isEmpty()) {
                existingProduct.setImageData(imageFile.getBytes());
                existingProduct.setImageName(imageFile.getOriginalFilename());
                existingProduct.setImageType(imageFile.getContentType());
            }


        }
        return repo.save(existingProduct);
    }

    public void deleteProduct(int prodId) {

         repo.deleteById(prodId);
    }

    public List<Product>searchProducts(String keyword)
    {
       return repo.searchProducts(keyword);
    }

}
