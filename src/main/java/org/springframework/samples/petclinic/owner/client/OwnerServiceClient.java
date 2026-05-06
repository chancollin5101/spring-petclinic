/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.owner.client;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.samples.petclinic.owner.Owner;

/**
 * Client abstraction for the Owner Management microservice. The monolith's
 * {@code OwnerController} talks through this port instead of the local
 * {@link org.springframework.samples.petclinic.owner.OwnerRepository} so that owner reads
 * and writes flow over HTTP to the extracted microservice.
 */
public interface OwnerServiceClient {

	Optional<Owner> findById(Integer id);

	Page<Owner> findByLastNameStartingWith(String lastName, Pageable pageable);

	Owner save(Owner owner);

}
