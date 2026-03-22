package com.lucienvirecourt.hamlet.adapter.out.persistence.jpa

import org.springframework.data.jpa.repository.JpaRepository

interface JpaUserSpringDataRepository : JpaRepository<UserJpaEntity, Long>
