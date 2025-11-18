package com.lrpa.app.persistance.repository;

import com.lrpa.app.persistance.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * @author ROMULO
 * @package com.lrpa.app.persistance.repository
 * @license Lrpa, zephyr cygnus
 * @since 7/9/2023
 */
public interface ImageRepository extends JpaRepository<Image,String> {
}
