package com.example.letalCosplay.service;

import java.util.List;

import com.example.letalCosplay.model.Cliente;

public interface IClienteService {

    List<Cliente> listar();

    Cliente guardar(Cliente cliente);

    Cliente buscarPorId(Integer id);
}
