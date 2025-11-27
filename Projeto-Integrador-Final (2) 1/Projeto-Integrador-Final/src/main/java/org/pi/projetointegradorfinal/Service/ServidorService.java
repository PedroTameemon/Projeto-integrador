package org.pi.projetointegradorfinal.Service;

import org.springframework.stereotype.Service;
import org.pi.projetointegradorfinal.Entity.Servidor;
import org.pi.projetointegradorfinal.Repository.ServidorRepository;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
@Transactional
@Service
public class ServidorService {

    private final ServidorRepository servidorRepository;

    public ServidorService(ServidorRepository servidorRepository) {
        this.servidorRepository = servidorRepository;
    }

    // 🔹 Constantes para evitar duplicação de mensagens
    private static final String MSG_NOT_FOUND = "Servidor não encontrado com ID: ";

    /**
     * Lista todos os servidores cadastrados.
     */
    @Transactional(readOnly = true)
    public List<Servidor> listarServidores() {
        return servidorRepository.findAll();
    }

    /**
     * Busca um servidor específico pelo ID.
     */
    @Transactional(readOnly = true)
    public Servidor buscarPorId(Long id) throws ResourceNotFoundException {
        return servidorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MSG_NOT_FOUND + id));
    }

    /**
     * Cria ou atualiza um servidor, garantindo integridade das relações.
     */
    @Transactional
    public Servidor salvarServidor(Servidor servidor) {
        if (servidor.getEventos() != null) {
            servidor.getEventos().forEach(e -> e.setServidor(servidor));
        }
        if (servidor.getVulnerabilidades() != null) {
            servidor.getVulnerabilidades().forEach(v -> v.setServidor(servidor));
        }
        return servidorRepository.save(servidor);
    }

    /**
     * Atualiza um servidor existente.
     */
    @Transactional
    public Servidor atualizarServidor(Long id, Servidor novosDados) throws ResourceNotFoundException {
        Servidor existente = buscarPorId(id);

        // Atualiza apenas os campos permitidos
        existente.setNome(novosDados.getNome());
        existente.setIp(novosDados.getIp());
        existente.setSistemaOperacional(novosDados.getSistemaOperacional());
        existente.setLocalizacao(novosDados.getLocalizacao());

        if (novosDados.getEventos() != null) {
            novosDados.getEventos().forEach(e -> e.setServidor(existente));
            existente.setEventos(novosDados.getEventos());
        }

        if (novosDados.getVulnerabilidades() != null) {
            novosDados.getVulnerabilidades().forEach(v -> v.setServidor(existente));
            existente.setVulnerabilidades(novosDados.getVulnerabilidades());
        }

        return servidorRepository.save(existente);
    }

    /**
     * Exclui um servidor, caso exista.
     */
    @Transactional
    public void deletarServidor(Long id) throws ResourceNotFoundException {
        if (!servidorRepository.existsById(id)) {
            throw new ResourceNotFoundException(MSG_NOT_FOUND + id);
        }
        servidorRepository.deleteById(id);
    }
}
