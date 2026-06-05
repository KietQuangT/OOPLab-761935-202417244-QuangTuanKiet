package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.PlayerException;

public interface Playable {
    public void play() throws PlayerException; // Thêm throws vào đây
}