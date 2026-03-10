package com.alura.forohub.api.controller;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import com.alura.forohub.api.domain.topico.DatosDetalleTopico;
import com.alura.forohub.api.domain.topico.DatosRegistroTopico;
import com.alura.forohub.api.domain.topico.Topico;
import com.alura.forohub.api.domain.topico.TopicoRepository;
import com.alura.forohub.api.domain.topico.DatosListaTopico;
import com.alura.forohub.api.domain.topico.DatosActualizacionTopico;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @Transactional
    @PostMapping
    public ResponseEntity registrarTopico(@RequestBody @Valid DatosRegistroTopico datos, UriComponentsBuilder uriComponentsBuilder){
        var guardarTopico = repository.save(new Topico(datos));
        var uri = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(guardarTopico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DatosDetalleTopico(guardarTopico));
    }

    @GetMapping
    public ResponseEntity<Page<DatosListaTopico>> listarTopico(@PageableDefault(size=10, sort = {"fechaCreacion"})Pageable paginacion) {
        var page = repository.findAllByActivoTrue(paginacion).map(DatosListaTopico::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id){
        var topico = repository.getReferenceById(id);
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @Transactional
    @PutMapping
    public ResponseEntity actualizar(@RequestBody @Valid DatosActualizacionTopico datos){
        var topico = repository.getReferenceById(datos.id());
        topico.actualizarInformaciones(datos);
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminar(@PathVariable Long id) {
        Topico topico = repository.getReferenceById(id);
        topico.eliminar();
        return ResponseEntity.noContent().build();
    }

}
