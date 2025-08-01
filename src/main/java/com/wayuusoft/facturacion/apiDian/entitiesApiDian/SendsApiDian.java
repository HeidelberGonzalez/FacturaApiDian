package com.wayuusoft.facturacion.apiDian.entitiesApiDian;



import lombok.*;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "sends")
public class SendsApiDian {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long idSends;

    @Column(name = "company_id", nullable = false)
    private Long companyId;

    @Column(name = "type_document_id", nullable = false)
    private Long typeDocumentId;

    @Column(name = "year")
    private Integer year;


    @Column(name = "next_consecutive", nullable = false)
    private Long nextConsecutive;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
