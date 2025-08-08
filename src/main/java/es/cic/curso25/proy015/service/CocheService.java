package es.cic.curso25.proy015.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import es.cic.curso25.proy015.model.Coche;
import es.cic.curso25.proy015.model.Garaje;
import es.cic.curso25.proy015.model.Multa;
import es.cic.curso25.proy015.repository.CocheRepository;
import es.cic.curso25.proy015.repository.GarajeRepository;
import es.cic.curso25.proy015.repository.MultaRepository;

@Service
@Transactional
public class CocheService {

    @Autowired
    CocheRepository cocheRepository;

    @Autowired
    MultaRepository multaRepository;

    @Autowired
    GarajeRepository garajeRepository;

    public Coche create(Coche coche) {
        // todo este primer bloque es por si el id del garaje es distinto de nulo cuando pasamos el Coche
        Garaje garaje = coche.getGaraje();
        Long idGaraje = garaje.getId();
        if (idGaraje != null) {
            Optional<Garaje> garajePosible = garajeRepository.findById(idGaraje);
            if (garajePosible.isEmpty()) {
                throw new RuntimeException("No hay ningún id de garaje en base de datos igual al que se pasa");
            }
            else { // ya sabemos que hay un registro con ese id en base de datos; veamos si es el mismo
                Garaje garajeEnBaseDeDatos = garajePosible.get(); // convertimos de Optional a Garaje
                // vamos a verificar que la Localizacion coincide tanto aquí como en el Garaje guardado en base de datos (ojo, esto puede
                // dar problemas en cuanto a si queremos poner la misma localización pero está escrita de modo diferente)
                String localizacionGaraje = garajeEnBaseDeDatos.getLocalizacion();
                Optional<Garaje> garajePorLocalizacionEnBaseDeDatosOptional = garajeRepository.findByLocalizacion(localizacionGaraje);
                    if (garajePorLocalizacionEnBaseDeDatosOptional.isEmpty()) {
                        throw new RuntimeException("El garaje que se ha pasado no es válido");
                    }
                    else {
                        Garaje garajePorLocalizacionEnBaseDeDatos = garajePorLocalizacionEnBaseDeDatosOptional.get();
                        Long idGarajePorLocalizacionEnBaseDeDatos = garajePorLocalizacionEnBaseDeDatos.getId();
                        if (idGaraje.equals(idGarajePorLocalizacionEnBaseDeDatos)) { // es decir, si las localizaciones son iguales
                                                                                     // (porque un garaje no cambia de localización)
                            // en este caso, todo está correcto; el Garaje que se le había pasado coincide con el de base de datos; todo bien 
                            // (habría una comprobación más fina, ver que los coches en el garaje también son los mismos, pero la omitimos)
                        }
                        else {
                            throw new RuntimeException("El garaje que se le ha pasado al Coche no es el mismo que el correspondiente en base de datos");
                        }
                    }
            }
        }
        else {
            garajeRepository.save(garaje);
        }
        for (Multa multa : coche.getMultas()) {
            multaRepository.save(multa);
        }
        coche = cocheRepository.save(coche);
        return coche;
    }

    public Coche update(Coche coche) {
        // todo este primer bloque es por si el id del garaje es distinto de nulo cuando pasamos el Coche
        Garaje garaje = coche.getGaraje();
        Long idGaraje = garaje.getId();
        if (idGaraje != null) {
            Optional<Garaje> garajePosible = garajeRepository.findById(idGaraje);
            if (garajePosible.isEmpty()) {
                throw new RuntimeException("No hay ningún id de garaje en base de datos igual al que se pasa");
            }
            else { // ya sabemos que hay un registro con ese id en base de datos; veamos si es el mismo
                Garaje garajeEnBaseDeDatos = garajePosible.get(); // convertimos de Optional a Garaje
                // vamos a verificar que la Localizacion coincide tanto aquí como en el Garaje guardado en base de datos (ojo, esto puede
                // dar problemas en cuanto a si queremos poner la misma localización pero está escrita de modo diferente)
                String localizacionGaraje = garajeEnBaseDeDatos.getLocalizacion();
                Optional<Garaje> garajePorLocalizacionEnBaseDeDatosOptional = garajeRepository.findByLocalizacion(localizacionGaraje);
                    if (garajePorLocalizacionEnBaseDeDatosOptional.isEmpty()) {
                        throw new RuntimeException("El garaje que se ha pasado no es válido");
                    }
                    else {
                        Garaje garajePorLocalizacionEnBaseDeDatos = garajePorLocalizacionEnBaseDeDatosOptional.get();
                        Long idGarajePorLocalizacionEnBaseDeDatos = garajePorLocalizacionEnBaseDeDatos.getId();
                        if (idGaraje.equals(idGarajePorLocalizacionEnBaseDeDatos)) { // es decir, si las localizaciones son iguales
                                                                                     // (porque un garaje no cambia de localización)
                            // en este caso, todo está correcto; el Garaje que se le había pasado coincide con el de base de datos; todo bien 
                            // (habría una comprobación más fina, ver que los coches en el garaje también son los mismos, pero la omitimos)
                        }
                        else {
                            throw new RuntimeException("El garaje que se le ha pasado al Coche no es el mismo que el correspondiente en base de datos");
                        }
                    }
            }
        }
        else {
            garajeRepository.save(garaje);
        }

        // y todo esto en caso de ser distinto de nulo el id de las multas en la lista de multas
        List<Multa> listaMultas = coche.getMultas();
        for (Multa multa : listaMultas) {
            Long idMulta = multa.getId();
            if (idMulta != null) {
                Optional<Multa> multaPosible = multaRepository.findById(idMulta);
                if (multaPosible.isEmpty()) {
                    throw new RuntimeException("No hay ningún id de multa en base de datos igual al que se pasa");
                }
                else { // ya sabemos que hay un registro con ese id en base de datos; veamos si es el mismo
                    Multa multaEnBaseDeDatos = multaPosible.get(); // convertimos de Optional a Multa
                    // vamos a verificar que la Referencia coincide tanto aquí como en la Multa guardada en base de datos
                    String referenciaMulta = multaEnBaseDeDatos.getReferencia();
                    Optional<Multa> multaPorReferenciaEnBaseDeDatosOptional = multaRepository.findMultaByReferencia(referenciaMulta);
                        if (multaPorReferenciaEnBaseDeDatosOptional.isEmpty()) {
                            throw new RuntimeException("La multa que se ha pasado no es válida");
                        }
                        else {
                            Multa multaPorReferenciaEnBaseDeDatos = multaPorReferenciaEnBaseDeDatosOptional.get();
                            Long idMultaPorReferenciaEnBaseDeDatos = multaPorReferenciaEnBaseDeDatos.getId();
                            if (idMulta.equals(idMultaPorReferenciaEnBaseDeDatos)) { // es decir, si las referencias son iguales
                                                                                        // (porque una multa no cambia de referencia)
                                // en este caso, todo está correcto; la Multa que se le había pasado coincide con la de base de datos; todo bien
                            }
                            else {
                                throw new RuntimeException("El garaje que se le ha pasado al Coche no es el mismo que el correspondiente en base de datos");
                            }
                        }
                }
            }
            else {
                multaRepository.save(multa);
            }
        }

        
        this.multar(coche);
        coche = cocheRepository.save(coche);
        return coche;


    }
    public Optional<Coche> get(Long id) {
        Optional<Coche> coche = cocheRepository.findById(id);
        return coche;
    }

    public List<Coche> get() {
        List<Coche> listaCoches = cocheRepository.findAll();
        return listaCoches;
    }

    public void multar(Coche coche) {
        Long id = coche.getId();
        // en realidad, como lo usaremos en update() y allí id no puede ser nulo, no haría falta dividir casos, pero lo hacemos por claridad
        if (id != null) {
            int plaza = coche.getPlaza();
            if (plaza == 0) {
                throw new RuntimeException("El coche pasado no tiene plaza asignada");
            }
            else {
                Optional<Coche> cocheAsignadoPlazaOptional = cocheRepository.findByPlaza(plaza);
                if (cocheAsignadoPlazaOptional.isEmpty()) {
                    throw new RuntimeException("No existe esta plaza en el parking"); // falta personalizar excepción
                }
                else {
                    Coche cocheAsignadoPlaza = cocheAsignadoPlazaOptional.get(); // de Optional a Coche
                    if (id.equals(cocheAsignadoPlaza.getId())) {
                    }
                    else {
                        List<Multa> listaMultas = coche.getMultas();
                        Multa multa = new Multa();
                        multa.setMotivo("Aparcar en una plaza errónea");
                        multa = multaRepository.save(multa); // persistimos la multa en base de datos
                        listaMultas.add(multa); // añadimos la multa (con id correspondiente) al campo listaMultas en Coche
                        coche.setMultas(listaMultas); // y actualizamos la lista en el coche
                    }
                }
            }
        }
        else {
            throw new RuntimeException("El id no puede ser nulo");
        }
    }

    public void delete(Long id) {
        cocheRepository.deleteById(id);
    }
}
