package com.seroter.epw.api.mapper;

import com.seroter.epw.api.dto.ProductSummaryDto;
import com.seroter.epw.api.model.CategoryRecord;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface CategoryMapper {

	@Select("""
		SELECT id, name, parent_id
		FROM category
		ORDER BY level, id
		""")
	List<CategoryRecord> findAllCategories();

	@Select("""
		SELECT
			p.id AS product_id,
			p.name,
			p.image_url,
			p.size,
			p.description,
			p.brand,
			ps.lowest_price
		FROM product p
		LEFT JOIN product_stats ps ON ps.product_id = p.id
		WHERE p.category_id = #{categoryId}
		ORDER BY p.id
		LIMIT #{limit} OFFSET #{offset}
		""")
	List<ProductSummaryDto> findProductsByCategory(
		@Param("categoryId") int categoryId,
		@Param("offset") int offset,
		@Param("limit") int limit
	);

	@Select("""
		SELECT COUNT(*)
		FROM product p
		WHERE p.category_id = #{categoryId}
		""")
	int countProductsByCategory(@Param("categoryId") int categoryId);
}
