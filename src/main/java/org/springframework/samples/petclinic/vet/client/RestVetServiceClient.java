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
package org.springframework.samples.petclinic.vet.client;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.samples.petclinic.vet.Specialty;
import org.springframework.samples.petclinic.vet.Vet;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Component
class RestVetServiceClient implements VetServiceClient {

	private static final int LARGE_PAGE_SIZE = 1000;

	private final RestClient restClient;

	RestVetServiceClient(@Value("${vet.service.url:http://localhost:8082}") String baseUrl) {
		this.restClient = RestClient.builder().baseUrl(baseUrl).build();
	}

	@Override
	public List<Vet> fetchAllVets() {
		VetListPayload payload = fetchPagePayload(1, LARGE_PAGE_SIZE);
		return toVets(payload.items());
	}

	@Override
	public VetPage fetchVetPage(int page, int pageSize) {
		VetListPayload payload = fetchPagePayload(page, pageSize);
		return new VetPage(toVets(payload.items()), payload.total());
	}

	private VetListPayload fetchPagePayload(int page, int pageSize) {
		try {
			VetListPayload payload = restClient.get()
				.uri(uriBuilder -> uriBuilder.path("/api/v1/vets")
					.queryParam("page", page)
					.queryParam("pageSize", pageSize)
					.build())
				.retrieve()
				.body(new ParameterizedTypeReference<VetListPayload>() {
				});
			if (payload == null) {
				return new VetListPayload(List.of(), 0);
			}
			return payload;
		}
		catch (RestClientResponseException ex) {
			throw new RuntimeException(extractErrorMessage(ex), ex);
		}
	}

	private static List<Vet> toVets(List<VetPayload> payloads) {
		List<Vet> vets = new ArrayList<>();
		if (payloads == null) {
			return vets;
		}
		for (VetPayload payload : payloads) {
			vets.add(toVet(payload));
		}
		return vets;
	}

	private static Vet toVet(VetPayload payload) {
		Vet vet = new Vet();
		vet.setId(payload.id());
		vet.setFirstName(payload.firstName());
		vet.setLastName(payload.lastName());
		if (payload.specialties() != null) {
			for (SpecialtyPayload specialtyPayload : payload.specialties()) {
				Specialty specialty = new Specialty();
				specialty.setId(specialtyPayload.id());
				specialty.setName(specialtyPayload.name());
				vet.addSpecialty(specialty);
			}
		}
		return vet;
	}

	private String extractErrorMessage(RestClientResponseException ex) {
		ServiceErrorResponse body = ex.getResponseBodyAs(ServiceErrorResponse.class);
		if (body != null && body.error() != null) {
			return body.error();
		}
		return ex.getMessage();
	}

}
