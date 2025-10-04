package com.group24.repository;

import com.group24.dto.ProviderSearchDTO;
import com.group24.entity.Providers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SearchRepository extends JpaRepository<Providers, String> {

    @Query(value = """
        SELECT 
            p.provider_id AS providerID,
            p.created_at AS createdAt,
            p.name,
            p.email,
            p.phone,
            p.description,
            p.profile_pic_url AS profilePicUrl,
            p.status::text AS status,
            p.street_name AS streetName,
            p.unit_no AS unitNo,
            p.city,
            p.post_code AS postCode,
            p.avg_rating::numeric AS avgRating,
            p.review_count AS reviewCount,
            p.search_keywords AS searchKeywords,
            p.tags,
            s.service_type AS serviceType,
            s.price_hour::numeric AS price
        FROM Providers p
        JOIN Services s ON s.provider_id = p.provider_id
        WHERE p.city = :city
          AND (
              to_tsvector('english',
                  coalesce(p.name,'') || ' ' ||
                  coalesce(p.description,'') || ' ' ||
                  coalesce(p.search_keywords,'') || ' ' ||
                  coalesce(p.tags,'') || ' ' ||
                  coalesce(s.service_type,'')
              ) @@ plainto_tsquery('english', :keyword)
              OR similarity(p.name, :keyword) > 0.2
              OR similarity(p.description, :keyword) > 0.2
              OR similarity(s.service_type, :keyword) > 0.2
          )
        ORDER BY ts_rank_cd(
            to_tsvector('english',
                coalesce(p.name,'') || ' ' ||
                coalesce(p.description,'') || ' ' ||
                coalesce(p.search_keywords,'') || ' ' ||
                coalesce(p.tags,'') || ' ' ||
                coalesce(s.service_type,'')
            ),
            plainto_tsquery('english', :keyword)
        ) DESC
    """, nativeQuery = true)
    List<ProviderSearchDTO> searchProviders(@Param("keyword") String keyword,
                                            @Param("city") String city);
}
