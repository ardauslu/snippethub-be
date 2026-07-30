package com.snippethub.shared;

/**
 * Diger moduller tarafindan kullanilan, User entity'sini disariya
 * sizdirmayan minimal kullanici temsili (module boundary icin).
 */
public record AuthenticatedUser(Long id, String username, String email) {
}
