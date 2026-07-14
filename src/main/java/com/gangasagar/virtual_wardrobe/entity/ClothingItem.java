package com.gangasagar.virtual_wardrobe.entity;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.gangasagar.virtual_wardrobe.enums.Fit;
import com.gangasagar.virtual_wardrobe.enums.LaundryStatus;
import com.gangasagar.virtual_wardrobe.enums.Pattern;
import com.gangasagar.virtual_wardrobe.enums.SleeveType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "clothing_items")
@Getter
@Setter
@NoArgsConstructor
public class ClothingItem extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "clothing_id")
    private Long clothingId;

    // Owner
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Category
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    // Brand
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    private Brand brand;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 255)
    private String description;

    @Column(name = "primary_color", nullable = false, length = 50)
    private String primaryColor;

    @Column(name = "secondary_color", length = 50)
    private String secondaryColor;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private Pattern pattern;

    @Column(length = 50)
    private String material;

    @Enumerated(EnumType.STRING)
    @Column(name = "sleeve_type", length = 30)
    private SleeveType sleeveType;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private Fit fit;

    // Seasons
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "clothing_item_seasons",
            joinColumns = @JoinColumn(name = "clothing_id"),
            inverseJoinColumns = @JoinColumn(name = "season_id")
    )
    private Set<Season> seasons = new HashSet<>();

    // Occasions
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "clothing_item_occasions",
            joinColumns = @JoinColumn(name = "clothing_id"),
            inverseJoinColumns = @JoinColumn(name = "occasion_id")
    )
    private Set<Occasion> occasions = new HashSet<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "laundry_status", length = 30)
    private LaundryStatus laundryStatus;

    @Column(nullable = false)
    private Boolean favorite = false;

    @Column(name = "wear_count", nullable = false)
    private Integer wearCount = 0;

    @Column(name = "last_worn")
    private LocalDateTime lastWorn;

    @OneToMany(
        mappedBy = "clothingItem",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    private Set<ClothingImage> images = new HashSet<>();

    
}