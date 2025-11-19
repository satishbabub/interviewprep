package main.java.com.algo;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * This service return account detail according to accountId Implement cache
 * inside service to make it faster
 */
//@Service
public class AccountService {

    Map<Long, Account> accountCache = new HashMap<>();

    /**
     * @return account detail of this accountId
     */
    public Account getAccountById(long accountId) {
        if(accountCache.containsKey(accountId)){
            return (Account) accountCache.get(accountId);
        }
        Account acct = fetchAccountFromRemoteServer(accountId);
        accountCache.put(accountId, acct);
        return acct;
    }

    /**
     * Call remote server to retrieve account detail of given id
     */
    private Account fetchAccountFromRemoteServer(long accountId) {
        // assume there is code send http request and get http response
        // no need to write any code here
        return null;

    }

    //Return a list of account details matching the account IDs
    public List<Account> filterAccount(List<Long> accountIdList, List<Account> accountList) {

        accountList.parallelStream().filter(account -> accountIdList.contains(account)).toList();
        Map<Long, Account> accountMap = new HashMap<>(accountIdList.size());
        for (Account acct:accountList) {
            accountMap.put(acct.getId(), acct);
        }
        List<Account> result = new ArrayList<>();
        for (Long id:accountIdList) {
            result.add(accountMap.get(id));
        }
        return result;
    }
}
