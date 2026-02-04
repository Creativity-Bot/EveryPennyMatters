package com.seroter.epw.api.mapper;

import com.seroter.epw.api.dto.BestDealDto;
import com.seroter.epw.api.dto.ProductDetailDto;
import com.seroter.epw.api.dto.ProductPriceDto;
import com.seroter.epw.api.dto.ProductSummaryDto;
import com.seroter.epw.api.dto.TopSavingDto;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ProductMapper {

	@Select("""
		<script>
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
		<where>
			<if test="keyword != null and keyword != ''">
				p.name LIKE CONCAT('%', #{keyword}, '%')
			</if>
		</where>
		ORDER BY p.id
		LIMIT #{limit} OFFSET #{offset}
		</script>
		""")
	List<ProductSummaryDto> searchProducts(
		@Param("keyword") String keyword,
		@Param("offset") int offset,
		@Param("limit") int limit
	);

	@Select("""
		<script>
		SELECT COUNT(*)
		FROM product p
		<where>
			<if test="keyword != null and keyword != ''">
				p.name LIKE CONCAT('%', #{keyword}, '%')
			</if>
		</where>
		</script>
		""")
	int countProducts(@Param("keyword") String keyword);

	@Select("""
		SELECT
			p.id AS product_id,
			p.name,
			p.brand,
			p.description,
			p.size
		FROM product p
		WHERE p.id = #{productId}
		""")
	ProductDetailDto findProductDetail(@Param("productId") int productId);

	@Select("""
		SELECT
			s.name AS supermarket,
			s.logo_url,
			s.website,
			pp.price
		FROM product_price pp
		JOIN supermarket s ON s.id = pp.supermarket_id
		WHERE pp.product_id = #{productId}
		ORDER BY pp.price ASC
		""")
	List<ProductPriceDto> findPricesByProductId(@Param("productId") int productId);

	@Select("""
		SELECT
			p.id AS product_id,
			p.name,
			p.image_url,
			ps.lowest_price
		FROM product_stats ps
		JOIN product p ON p.id = ps.product_id
		ORDER BY ps.lowest_price ASC
		LIMIT #{limit}
		""")
	List<BestDealDto> findBestDeals(@Param("limit") int limit);

	@Select("""
		SELECT
			p.id AS product_id,
			p.name,
			p.image_url,
			ps.lowest_price,
			ps.highest_price,
			ps.price_gap
		FROM product_stats ps
		JOIN product p ON p.id = ps.product_id
		ORDER BY ps.price_gap DESC
		LIMIT #{limit}
		""")
	List<TopSavingDto> findTopSavings(@Param("limit") int limit);
}
