package com.shopping.aada.repository;

import java.util.List;

import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import com.shopping.aada.model.ItemDocument;

public interface ItemSearchRepository extends ElasticsearchRepository<ItemDocument, Long> {

	@Query("""
						{
			    "bool": {
			        "must": [
			            {
			                "multi_match": {
			                    "query": "?0",
			                    "fields": [
			                        "itemName^3",
			                        "itemDescription"
			                    ],
			                    "fuzziness": "AUTO"
			                }
			            }
			        ],
			        "filter": [
			            {
			                "term": {
			                    "categoryId": ?1
			                }
			            },
			            {
			                "term": {
			                    "subCategoryId": ?2
			                }
			            }
			        ]
			    }
			}
						""")
	List<ItemDocument> searchItem(String keyword, Long categoryId, Long subCategoryId);

}
