package com.example.product_service.repository;

import com.example.product_service.dto.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.UUID;

@Mapper
public interface ProductRepository {
  @Select("select * from products order by created_at desc")
  List<Product> findAll();

  @Select("select * from products where product_id = #{id}")
  Product findById(UUID id);

  @Insert("""
    insert into products(name, price, category_id, created_at, updated_at)
    values (#{name}, #{price}, #{categoryId}, now(), now())
  """)
  int insert(Product p);

  @Update("""
    update products
    set name = #{name}, price = #{price}, category_id = #{categoryId}, updated_at = now()
    where product_id = #{productId}
  """)
  int update(Product p);

  @Delete("delete from products where product_id = #{id}")
  int delete(UUID id);
}
