package es.cic.curso25.proy015.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.cic.curso25.proy015.model.Coche;
import es.cic.curso25.proy015.model.Multa;
import es.cic.curso25.proy015.service.CocheService;

@RestController
@RequestMapping("/coche")
public class CocheController {

    @Autowired
    private CocheService cocheService;

    // nota: no vamos a permitir objetos Estado nulos, ni tipoEstado nulos; al menos, debería ser "CREADO". Permitimos ids de Estado nulos tanto en create() como en
    // update(), pero sólo permitimos ids de Estado no nulos en update (quizás para homogeneizar código deberíamos permitirlo y realizar en create() de Service las
    // mismas comprobaciones que en update() de Service)
    // CREATE
    @PostMapping
    public Coche create(@RequestBody(required = true) Coche coche) {
        if (coche.getId() != null) { // la asignación del id del coche se ha de hacer obligatoriamente en base de datos
            throw new IntentoCreacionSecurityException("Se ha intentado crear un coche con id nulo");
        }
        else {
            if (coche.getGaraje() != null) { // si el garaje no es nulo
                if (coche.getMultas() != null) { // si las multas son no nulas (en caso de no haberlas, que la lista sea vacía)
                    // no me importa si la lista está vacía, pues en tal caso no se recorrerá nada
                    // tampoco me importa si el id de Garaje es no nulo, porque puede serlo y que lo sea porque ya existe en base de datos
                    // (habrá que comprobar que coincide el id con los datos asociados)
                    for (Multa multa : coche.getMultas())
                        if (multa.getId() != null) { // la asignación del id de la multa se ha de hacer obligatoriamente en base de datos
                            throw new IdMultaNoNuloException("Se ha intentado crear un coche en que alguna de sus multas tiene id preasignado");
                        }
                    coche = cocheService.create(coche);
                    return coche;
                }
                else {
                    throw new MultasNulasException("Se ha intentado crear un coche cuyas multas son nulas");
                }
            } 
            else { // el garaje habría venido como null
                throw new GarajeNuloException("Se ha intentado crear un coche cuyo garaje es nulo");
            }
        }
    }

    // GET (1)
    @GetMapping("/{id}")
    public Optional<Coche> get(@PathVariable(required = true) Long id) {
        Optional<Coche> coche = cocheService.get(id);
        return coche;
    }

    // GET (All)
    @GetMapping
    public List<Coche> get() {
        List<Coche> listaCoches = cocheService.get();
        return listaCoches;
    }

    // UPDATE
    @PutMapping("/{id}")
    public Coche update(@RequestBody(required = true) Coche coche, @PathVariable(required = true) Long id) { // el required = true en id
                                                                                                             // lo ponemos por comodidad
        if (id.equals(coche.getId())) { // si los id del body y de la URL coinciden
            if (cocheService.get(id).isPresent()) { // si el id se puede leer, es decir, si se encuentra en base de datos
                if (coche.getGaraje() != null) { // si el garaje no es nulo
                    if (coche.getMultas() != null) { // si las multas son no nulas (en caso de no haberlas, que la lista sea vacía)
                        // no me importa si la lista está vacía, pues en tal caso no se recorrerá nada
                        // tampoco me importa si el id de Garaje es no nulo, porque puede serlo y que lo sea porque ya existe en base de datos
                        // (habrá que comprobar que coincide el id con los datos asociados)
                        // omitimos la verificación del id de cada Multa; nos ocuparemos en Service de los problemas derivados
                        coche = cocheService.update(coche);
                        return coche;
                    }
                    else {
                        throw new MultasNulasException("Se ha intentado crear un coche cuyas multas son nulas");
                    }
                }
                else {
                    throw new GarajeNuloException("Se ha intentado actualizar un coche pasándole un garaje nulo");
                }
            }
            else { // si el registro no se puede leer, es decir, si no se encuentra en base de datos
                throw new IntentoActualizacionSecurityException("Se ha intentado modificar un registro que no está en base de datos");
            }
        }
        else { // si las ids del body y de la URL no coinciden
            throw new IdsNoCoincidenException("Se ha intentado enviar una petición en que el id del body no coincide con la de la URL");
        }

    }
    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable(required = true) Long id) {
        cocheService.delete(id);
    }
}


