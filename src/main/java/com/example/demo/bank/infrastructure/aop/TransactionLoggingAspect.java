package com.example.demo.bank.infrastructure.aop;

import com.example.demo.bank.domain.model.Transaction;
import com.example.demo.bank.domain.ports.out.TransactionHistoryPort;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionLoggingAspect {

    private final TransactionHistoryPort historyPort;

    public TransactionLoggingAspect(TransactionHistoryPort historyPort) {
        this.historyPort = historyPort;
    }

    @Around("@annotation(logTransaction)")
    public Object logTransaction(ProceedingJoinPoint pjp, LogTransaction logTransaction) throws Throwable {
        Object result = pjp.proceed();

        if (result instanceof Transaction transaction) {
            if (transaction.getType() == null) {
                transaction.setType(logTransaction.type());
            }
            historyPort.save(transaction);
        }

        return result;
    }
}

