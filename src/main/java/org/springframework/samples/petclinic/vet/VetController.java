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
package org.springframework.samples.petclinic.vet;

import java.util.List;

import org.springframework.samples.petclinic.vet.client.VetServiceClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @author Juergen Hoeller
 * @author Mark Fisher
 * @author Ken Krebs
 * @author Arjen Poutsma
 */
@Controller
class VetController {

	private static final int HTML_PAGE_SIZE = 5;

	private final VetServiceClient vetServiceClient;

	public VetController(VetServiceClient vetServiceClient) {
		this.vetServiceClient = vetServiceClient;
	}

	@GetMapping("/vets.html")
	public String showVetList(@RequestParam(defaultValue = "1") int page, Model model) {
		// Here we are returning an object of type 'Vets' rather than a collection of Vet
		// objects so it is simpler for Object-Xml mapping
		VetServiceClient.VetPage paginated = vetServiceClient.fetchVetPage(page, HTML_PAGE_SIZE);
		return addPaginationModel(page, paginated, model);
	}

	private String addPaginationModel(int page, VetServiceClient.VetPage paginated, Model model) {
		List<Vet> listVets = paginated.items();
		long total = paginated.total();
		int totalPages = (int) ((total + HTML_PAGE_SIZE - 1) / HTML_PAGE_SIZE);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", totalPages);
		model.addAttribute("totalItems", total);
		model.addAttribute("listVets", listVets);
		return "vets/vetList";
	}

	@GetMapping({ "/vets" })
	public @ResponseBody Vets showResourcesVetList() {
		// Here we are returning an object of type 'Vets' rather than a collection of Vet
		// objects so it is simpler for JSon/Object mapping
		Vets vets = new Vets();
		vets.getVetList().addAll(vetServiceClient.fetchAllVets());
		return vets;
	}

}
