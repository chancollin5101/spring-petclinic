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

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.samples.petclinic.owner.OwnerRepository;

/**
 * Test-only bean that replaces {@link RestOwnerServiceClient} with an in-process
 * implementation backed by the local {@link OwnerRepository}. Integration tests that boot
 * the full Spring application don't have the Owner Management microservice running, so
 * the production HTTP client would fail. Importing this configuration short-circuits the
 * HTTP hop and exercises the controllers end-to-end against the embedded database.
 */
@TestConfiguration(proxyBeanMethods = false)
public class InProcessOwnerServiceClientConfig {

	@Bean
	@Primary
	OwnerServiceClient ownerServiceClient(OwnerRepository owners) {
		return new InProcessOwnerServiceClient(owners);
	}

	private static final class InProcessOwnerServiceClient implements OwnerServiceClient {

		private final OwnerRepository owners;

		private InProcessOwnerServiceClient(OwnerRepository owners) {
			this.owners = owners;
		}

		@Override
		public Optional<Owner> findById(Integer id) {
			return this.owners.findById(id);
		}

		@Override
		public Page<Owner> findByLastNameStartingWith(String lastName, Pageable pageable) {
			String prefix = (lastName == null) ? "" : lastName;
			return this.owners.findByLastNameStartingWith(prefix, pageable);
		}

		@Override
		public Owner save(Owner owner) {
			return this.owners.save(owner);
		}

	}

}
