import { ApolloClient, InMemoryCache, HttpLink } from '@apollo/client';

// Using individual service endpoints instead of gateway
const httpLink = new HttpLink({
  uri: 'http://localhost:8081/graphql',  // Movies Service - for suggestedMovies and movie queries
  credentials: 'include',
});

const client = new ApolloClient({
  link: httpLink,
  cache: new InMemoryCache(),
});

export default client;
