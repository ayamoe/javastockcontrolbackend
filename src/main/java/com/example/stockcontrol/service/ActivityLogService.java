package com.example.stockcontrol.service;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.stockcontrol.entity.ActivityLog;
import com.example.stockcontrol.entity.Users;
import com.example.stockcontrol.entity.product.Item;
import com.example.stockcontrol.repository.ActivityLogRepository;
import com.example.stockcontrol.repository.UsersRepository;
import com.example.stockcontrol.repository.products.ItemRepository;
@Service
public class ActivityLogService extends BaseService<ActivityLog, Integer>  {
       private final ItemRepository itemRepository;
       private final UsersRepository userRepository;
       private final ActivityLogRepository activityLogRepository;
      
       public ActivityLogService(ItemRepository itemRepository,UsersRepository userRepository,ActivityLogRepository activityLogRepository){
              this.userRepository=userRepository;
              this.itemRepository=itemRepository;
              this.activityLogRepository=activityLogRepository;
       }
       @Override
       public JpaRepository<ActivityLog,Integer> repository(){
              return activityLogRepository;
       }
       public  void addActivity(Long ItemID,String Action,String  Remarks){
               Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();
          System.out.println(authentication.getName());
                                   Users user = userRepository
                            .findByUsername(authentication.getName())
                            .orElseThrow(() -> new RuntimeException(
                                   "User not found: " + authentication.getName()
                            ));

                            Item item = itemRepository
                            .findById(ItemID)
                            .orElseThrow(() -> new RuntimeException(
                                   "Item not found: " + ItemID
                            ));
           ActivityLog activity = new ActivityLog(
                Action,LocalDateTime.now(),Remarks,item,user
                );
           save(activity);
                
       }

}
