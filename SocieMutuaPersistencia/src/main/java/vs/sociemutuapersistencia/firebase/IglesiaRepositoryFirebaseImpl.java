package vs.sociemutuapersistencia.firebase;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import vs.sociemutuadominio.exceptions.PersistenceException;
import vs.sociemutuadominio.interfaces.IIglesiaRepository;
import vs.sociemutuadominio.models.Iglesia;

/**
 * Esta clase se encarga de la persistencia de las iglesias en la base de datos en Firebase.
 * @author Samuel Vega
 */
public class IglesiaRepositoryFirebaseImpl implements IIglesiaRepository {

    @Override
    public Iglesia guardar(Iglesia iglesia) throws PersistenceException {
        Firestore db = FirestoreClient.getFirestore();
        Map<String, Object> docData = new HashMap<>();
        
        docData.put("id_local", iglesia.getId());
        docData.put("nombre", iglesia.getNombre());
        docData.put("saldo", iglesia.getSaldo());
        docData.put("pastor", iglesia.getPastor());
        
        try {
            db.collection("iglesias").document(String.valueOf(iglesia.getId())).set(docData).get();
            return iglesia;
        } catch(InterruptedException | ExecutionException e) {
            throw new PersistenceException("Error de conexion con Firebase");
        }
    }

    @Override
    public Iglesia buscarPorId(Long id) throws PersistenceException { return null; }

    @Override
    public List<Iglesia> obtenerTodos() throws PersistenceException {
        Firestore db = FirestoreClient.getFirestore();
        List<Iglesia> iglesias = new ArrayList<>();
        
        try {
            ApiFuture<QuerySnapshot> future = db.collection("iglesias").orderBy("id_local", com.google.cloud.firestore.Query.Direction.ASCENDING).get();
            
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            
            for(QueryDocumentSnapshot doc : documents) {
                Iglesia iglesia = new Iglesia();
                
                if(doc.getLong("id_local") != null) iglesia.setId(doc.getLong("id_local"));
                iglesia.setNombre(doc.getString("nombre"));
                iglesia.setSaldo(doc.getDouble("saldo"));
                iglesia.setPastor(doc.getString("pastor"));

                iglesias.add(iglesia);
            }
            
            return iglesias;
        }catch(InterruptedException | ExecutionException e) {
            throw new PersistenceException("Error al descargar el respaldo de Iglesias: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Iglesia iglesia) throws PersistenceException { guardar(iglesia); }

    @Override
    public void eliminar(Long id) throws PersistenceException {
        FirestoreClient.getFirestore().collection("iglesias").document(String.valueOf(id)).delete();
    }

    @Override
    public List<Iglesia> obtenerPorNombre(String nombre) throws PersistenceException {
        return null;
    }
    
}
