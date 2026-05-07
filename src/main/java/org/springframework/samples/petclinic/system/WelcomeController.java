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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
class WelcomeController {

	static final String DEFAULT_VIEW = "welcome";

	private final SystemPlatformClient platformClient;

	WelcomeController() {
		this(null);
	}

	@Autowired
	WelcomeController(SystemPlatformClient platformClient) {
		this.platformClient = platformClient;
	}

	@GetMapping("/")
	public String welcome() {
		if (this.platformClient == null) {
			return DEFAULT_VIEW;
		}
		try {
			WelcomeResponse response = this.platformClient.fetchWelcome();
			if (response != null && response.view() != null && !response.view().isBlank()) {
				return response.view();
			}
		}
		catch (RuntimeException ignored) {
			// Platform microservice unavailable; fall back to the default view so the
			// monolith's home page keeps rendering.
		}
		return DEFAULT_VIEW;
	}

}
