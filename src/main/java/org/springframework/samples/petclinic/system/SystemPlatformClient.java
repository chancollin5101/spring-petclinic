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
package org.springframework.samples.petclinic.system;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Thin REST client used to delegate the System &amp; Platform endpoints to the
 * {@code spring-petclinic-platform} microservice. Callers handle failures (callers decide
 * how to fall back when the platform service is unavailable).
 */
@Component
public class SystemPlatformClient {

	private final RestClient restClient;

	public SystemPlatformClient(@Value("${platform.service.url:http://localhost:8081}") String baseUrl) {
		this.restClient = RestClient.builder().baseUrl(baseUrl).build();
	}

	public WelcomeResponse fetchWelcome() {
		return this.restClient.get().uri("/api/v1/system/welcome").retrieve().body(WelcomeResponse.class);
	}

	public void triggerCrash() {
		this.restClient.get().uri("/api/v1/system/oups").retrieve().toBodilessEntity();
	}

}
