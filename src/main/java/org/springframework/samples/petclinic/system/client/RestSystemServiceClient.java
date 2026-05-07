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
package org.springframework.samples.petclinic.system.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Component
class RestSystemServiceClient implements SystemServiceClient {

	private final RestClient restClient;

	RestSystemServiceClient(@Value("${system.service.url:http://localhost:8081}") String baseUrl) {
		this.restClient = RestClient.builder().baseUrl(baseUrl).build();
	}

	@Override
	public WelcomeResponse fetchWelcome() {
		return restClient.get().uri("/api/v1/welcome").retrieve().body(WelcomeResponse.class);
	}

	@Override
	public void triggerCrash() {
		try {
			restClient.get().uri("/api/v1/crash").retrieve().toBodilessEntity();
		}
		catch (RestClientResponseException ex) {
			throw new RuntimeException(extractErrorMessage(ex));
		}
	}

	private String extractErrorMessage(RestClientResponseException ex) {
		ServiceErrorResponse body = ex.getResponseBodyAs(ServiceErrorResponse.class);
		if (body != null && body.error() != null) {
			return body.error();
		}
		return ex.getMessage();
	}

}
