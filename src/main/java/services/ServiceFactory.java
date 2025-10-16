package services;
/**
 *
 * @author Tristan Regnier
 */

public class ServiceFactory {

    public static SkaterService getSkaterService() {
        return new SkaterService();
    }

    public static TrickService getTrickService() {
        return new TrickService();
    }

    public static CommentService getCommentService() {
        return new CommentService();
    }

    public static  VoteService getVoteService() { return new VoteService();}


}
