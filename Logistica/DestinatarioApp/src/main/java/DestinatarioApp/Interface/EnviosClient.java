package DestinatarioApp.Interface;

import DestinatarioApp.Entity.EnvioModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

// Feign Client (igual)
@FeignClient(name = "envios-client", url = "${envios.service.url}", path = "/envios")
public interface EnviosClient {
    @GetMapping
    List<EnvioModel> findByDestinatario(@RequestParam("destinatarioId") Long destinatarioId);
}
