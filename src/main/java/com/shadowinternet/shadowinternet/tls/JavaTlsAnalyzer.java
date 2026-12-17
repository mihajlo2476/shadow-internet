package com.shadowinternet.shadowinternet.tls;

import org.springframework.stereotype.Component;

import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Component
public class JavaTlsAnalyzer implements TlsAnalyzer{

    @Override
    public TlsResult analyze(String domain) {
        List<String> errors = new ArrayList<>();

        String protocol = null;
        String cipherSuite = null;
        String issuer = null;
        String subject = null;
        LocalDate validFrom = null;
        LocalDate validUntil = null;
        List<String> subjectAlternativeNames = new ArrayList<>();

        SSLSocketFactory sslSocketFactory = (SSLSocketFactory) SSLSocketFactory.getDefault();

           try (SSLSocket socket = (SSLSocket) sslSocketFactory.createSocket(domain, 443)){
               SSLParameters parameters = socket.getSSLParameters();
               parameters.setEndpointIdentificationAlgorithm("HTTPS");
               socket.setSSLParameters(parameters);

               socket.startHandshake();

               SSLSession session = socket.getSession();

               protocol = session.getProtocol();
               cipherSuite = session.getCipherSuite();

               Certificate[] certs = session.getPeerCertificates();
               X509Certificate cert = (X509Certificate) certs[0];

               issuer = cert.getIssuerX500Principal().getName();
               subject = cert.getSubjectX500Principal().getName();

               validFrom = cert.getNotBefore().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
               validUntil = cert.getNotAfter().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

               Collection<List<?>> sanEntries = cert.getSubjectAlternativeNames();

               if(sanEntries != null) {
                   for(List<?> sanEntry : sanEntries) {
                       Integer type = (Integer) sanEntry.getFirst();
                       if(type == 2 || type == 7) {
                           subjectAlternativeNames.add((String) sanEntry.get(1));
                       }
                   }
               }

           }catch (IOException | CertificateParsingException e)
           {
               errors.add("Tls analysis failed: " + e.getMessage());
           }
           return new TlsResult(domain, 443, protocol, cipherSuite, issuer, subject, validFrom, validUntil, subjectAlternativeNames, errors);
       }
    }
