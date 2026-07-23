package com.pastevault.core.repository;

import com.pastevault.core.model.entity.PasteMetaData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PasteMetadataRepository extends JpaRepository<PasteMetaData,Long> {

}
