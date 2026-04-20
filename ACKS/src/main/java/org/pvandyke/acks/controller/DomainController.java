package org.pvandyke.acks.controller;

import org.pvandyke.acks.dao.Realm;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/realms")
public class DomainController {

    public ResponseEntity<Realm> BuildRandomRealm() {

    }

}
