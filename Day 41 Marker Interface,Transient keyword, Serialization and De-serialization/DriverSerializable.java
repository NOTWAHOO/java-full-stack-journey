

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DriverSerializable {

	public static void main(String[] args) throws IOException {
		MessageSerialization serialization = new MessageSerialization();
		Message message = new Message("MSG1", "Kya kar rahi ho", "User879");
		serialization.serializeMsh(message);

	}

}
