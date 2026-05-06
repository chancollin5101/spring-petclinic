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

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Component
class RestOwnerServiceClient implements OwnerServiceClient {

	private static final String OWNERS_PATH = "/api/v1/owners";

	private final RestClient restClient;

	RestOwnerServiceClient(RestClient.Builder builder,
			@Value("${owner.service.url:http://localhost:8081}") String baseUrl) {
		this.restClient = builder.baseUrl(baseUrl).build();
	}

	@Override
	public Optional<Owner> findById(Integer id) {
		try {
			Owner owner = this.restClient.get().uri(OWNERS_PATH + "/{id}", id).retrieve().body(Owner.class);
			return Optional.ofNullable(owner);
		}
		catch (HttpClientErrorException.NotFound ex) {
			return Optional.empty();
		}
	}

	@Override
	public Page<Owner> findByLastNameStartingWith(String lastName, Pageable pageable) {
		OwnerListResponse response = this.restClient.get()
			.uri(uriBuilder -> uriBuilder.path(OWNERS_PATH)
				.queryParam("page", pageable.getPageNumber() + 1)
				.queryParam("pageSize", pageable.getPageSize())
				.queryParamIfPresent("lastName", Optional.ofNullable(lastName).filter(s -> !s.isEmpty()))
				.build())
			.retrieve()
			.body(OwnerListResponse.class);

		List<Owner> items = (response == null) ? List.of() : response.items();
		long total = (response == null) ? 0L : response.total();
		return new PageImpl<>(items, pageable, total);
	}

	@Override
	public Owner save(Owner owner) {
		OwnerWriteRequest body = new OwnerWriteRequest(owner.getFirstName(), owner.getLastName(), owner.getAddress(),
				owner.getCity(), owner.getTelephone());

		Owner saved;
		if (owner.getId() == null) {
			saved = this.restClient.post()
				.uri(OWNERS_PATH)
				.contentType(MediaType.APPLICATION_JSON)
				.body(body)
				.retrieve()
				.body(Owner.class);
		}
		else {
			saved = this.restClient.put()
				.uri(OWNERS_PATH + "/{id}", owner.getId())
				.contentType(MediaType.APPLICATION_JSON)
				.body(body)
				.retrieve()
				.body(Owner.class);
		}

		if (saved != null && owner.getId() == null) {
			owner.setId(saved.getId());
		}
		return saved;
	}

}
