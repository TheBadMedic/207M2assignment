package dogapi;

import java.util.*;

/**
 * This BreedFetcher caches fetch request results to improve performance and
 * lessen the load on the underlying data source. An implementation of BreedFetcher
 * must be provided. The number of calls to the underlying fetcher are recorded.
 *
 * If a call to getSubBreeds produces a BreedNotFoundException, then it is NOT cached
 * in this implementation. The provided tests check for this behaviour.
 *
 * The cache maps the name of a breed to its list of sub breed names.
 */
public class CachingBreedFetcher implements BreedFetcher {
    private final BreedFetcher fetcher;
    private int callsMade = 0;
    private final HashMap<String, List<String>> cacheMap = new HashMap<>();

    public CachingBreedFetcher(BreedFetcher fetcher) {
    this.fetcher = fetcher;
    }

    @Override
    public List<String> getSubBreeds(String breed) throws BreedNotFoundException{
        if(this.cacheMap.containsKey(breed)){
            return this.cacheMap.get(breed);
        }
        this.callsMade += 1;
        ArrayList<String> subbreeds = new ArrayList<>(this.fetcher.getSubBreeds(breed));
        this.cacheMap.put(breed, subbreeds);
        return subbreeds;

    }

    public int getCallsMade() {
        return callsMade;
    }
}