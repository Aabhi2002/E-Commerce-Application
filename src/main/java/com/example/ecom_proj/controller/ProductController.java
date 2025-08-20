package com.example.ecom_proj.controller;

import com.example.ecom_proj.model.Product;
import com.example.ecom_proj.service.ProductService;
import org.apache.coyote.Request;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;


@RestController
@CrossOrigin                        // CROS ( bale error k liye kra h )
@RequestMapping("/api")


public class ProductController {

    @Autowired
    private ProductService service;





 @RequestMapping("/")
    public String product()
    {
        return "hey";

    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts()
    {
        return new ResponseEntity<>(service.getAllproduct(),HttpStatus.OK) ;
    }

    @PostMapping("/add")
    public void addprod(@RequestBody Product prod)
    {
        service.addprod(prod);
    }

    @GetMapping("/product/{prodId}")
  public ResponseEntity<Product> getProdById(@PathVariable int prodId)     //+>  @Pathvarible extract krega prodid ko URL me se
    {
        Product product = service.getProdById(prodId);

        if(product !=null)
        {
         return  new ResponseEntity<>(product,HttpStatus.OK);
        }

        else
             return new ResponseEntity<>(HttpStatus.NOT_FOUND);

//        return new ResponseEntity<>(service.getProdById(prodId),HttpStatus.OK) ;



    }

         @PostMapping("/product")
         public  ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile)
         {
            try
            {

                Product product1 = service.addProduct(product , imageFile);
                return new ResponseEntity<>(product1,HttpStatus.CREATED);
            }

            catch(Exception  e)
             {
                 return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
             }
         }

         //separate mapping for image according to frontend
         @GetMapping("/product/{productId}/image")
         public ResponseEntity<byte[]> getImageByProductId(@PathVariable int  productId)
         {
            Product product = service.getProdById(productId);
            byte[] imageFile =product.getImageData();

//            return ResponseEntity.ok()
//                    .header("Content-Type", product.getImageType())
//                    .body(imageFile);

            return ResponseEntity.ok()
                    .contentType(MediaType.valueOf(product.getImageType()))
                    .body(imageFile);

         }

         @PutMapping("/product/{prodId}")
     public ResponseEntity<String> updateProduct(@PathVariable int prodId , @RequestPart Product product, @RequestPart MultipartFile imageFile ) throws IOException {
             Product product1 = service.UpdateProd(prodId , product , imageFile);

            if(product1 !=null)
            {
                return new ResponseEntity<>("Updated", HttpStatus.OK);
            }

            else
            {
                return new ResponseEntity<>("Failed" , HttpStatus.BAD_REQUEST);
            }


         }


       @DeleteMapping("/product/{prodId}")
     public ResponseEntity<String> deleteProduct(@PathVariable int prodId)
       {
         Product product1 =  service.getProdById(prodId);

         if(product1 !=null)
         {
             service.deleteProduct(prodId);
             return new ResponseEntity<>("Deleted" , HttpStatus.OK);
         }

         else
         {
             return new ResponseEntity<>("Product Not Found",HttpStatus.BAD_REQUEST);
         }
       }


       @GetMapping("products/search")
       public ResponseEntity<List<Product>>searchProducts(@RequestParam String keyword)
       {
           System.out.println("Seraching with " + keyword);

          List<Product>products = service.searchProducts(keyword);
          return new ResponseEntity<>(products,HttpStatus.OK);

       }








}
