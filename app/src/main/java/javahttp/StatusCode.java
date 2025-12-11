package javahttp;

public enum StatusCode {
    Continue(100,"Continue"),
    SwitchingProtocols(101,"Switching Protocols"),
    Processing(102,"Processing"),
    EarlyHints(103,"Early Hints"),
    OK(200,"OK"),
    Created(201,"Created"),
    Accepted(202,"Accepted"),
    NonAuthoritativeInformation(203,"Non-Authoritative Information"),
    NoContent(204,"No Content"),
    ResetContent(205,"Reset Content"),
    PartialContent(206,"Partial Content"),
    MultiStatus(207,"Multi-Status"),
    AlreadyReported(208,"Already Reported"),
    Thisisfine(218,"This is fine (Apache Web Server)"),
    IMUsed(226,"IM Used"),
    MultipleChoices(300,"Multiple Choices"),
    MovedPermanently(301,"Moved Permanently"),
    Found(302,"Found"),
    SeeOther(303,"See Other"),
    NotModified(304,"Not Modified"),
    SwitchProxy(306,"Switch Proxy"),
    TemporaryRedirect(307,"Temporary Redirect"),
    ResumeIncomplete(308,"Resume Incomplete"),
    BadRequest(400,"Bad Request"),
    Unauthorized(401,"Unauthorized"),
    PaymentRequired(402,"Payment Required"),
    Forbidden(403,"Forbidden"),
    NotFound(404,"Not Found"),
    MethodNotAllowed(405,"Method Not Allowed"),
    NotAcceptable(406,"Not Acceptable"),
    ProxyAuthenticationRequired(407,"Proxy Authentication Required"),
    RequestTimeout(408,"Request Timeout"),
    Conflict(409,"Conflict"),
    Gone(410,"Gone"),
    LengthRequired(411,"Length Required"),
    PreconditionFailed(412,"Precondition Failed"),
    RequestEntityTooLarge(413,"Request Entity Too Large"),
    RequestURITooLong(414,"Request-URI Too Long"),
    UnsupportedMediaType(415,"Unsupported Media Type"),
    RequestedRangeNotSatisfiable(416,"Requested Range Not Satisfiable"),
    ExpectationFailed(417,"Expectation Failed"),
    Imateapot(418,"I'm a teapot"),
    PageExpired(419,"Page Expired (Laravel Framework)"),
    MethodFailure(420,"Method Failure (Spring Framework)"),
    MisdirectedRequest(421,"Misdirected Request"),
    UnprocessableEntity(422,"Unprocessable Entity"),
    Locked(423,"Locked"),
    FailedDependency(424,"Failed Dependency"),
    UpgradeRequired(426,"Upgrade Required"),
    PreconditionRequired(428,"Precondition Required"),
    TooManyRequests(429,"Too Many Requests"),
    RequestHeaderFieldsTooLarge(431,"Request Header Fields Too Large"),
    LoginTimeOut(440,"Login Time-out"),
    ConnectionClosedWithoutResponse(444,"Connection Closed Without Response"),
    RetryWith(449,"Retry With"),
    BlockedbyWindowsParentalControls(450,"Blocked by Windows Parental Controls"),
    UnavailableForLegalReasons(451,"Unavailable For Legal Reasons"),
    RequestHeaderTooLarge(494,"Request Header Too Large"),
    SSLCertificateError(495,"SSL Certificate Error"),
    SSLCertificateRequired(496,"SSL Certificate Required"),
    HTTPRequestSenttoHTTPSPort(497,"HTTP Request Sent to HTTPS Port"),
    InvalidToken(498,"Invalid Token (Esri)"),
    ClientClosedRequest(499,"Client Closed Request"),
    InternalServerError(500,"Internal Server Error"),
    NotImplemented(501,"Not Implemented"),
    BadGateway(502,"Bad Gateway"),
    ServiceUnavailable(503,"Service Unavailable"),
    GatewayTimeout(504,"Gateway Timeout"),
    HTTPVersionNotSupported(505,"HTTP Version Not Supported"),
    VariantAlsoNegotiates(506,"Variant Also Negotiates"),
    InsufficientStorage(507,"Insufficient Storage"),
    LoopDetected(508,"Loop Detected"),
    BandwidthLimitExceeded(509,"Bandwidth Limit Exceeded"),
    NotExtended(510,"Not Extended"),
    NetworkAuthenticationRequired(511,"Network Authentication Required"),
    UnknownError(520,"Unknown Error"),
    WebServerIsDown(521,"Web Server Is Down"),
    ConnectionTimedOut(522,"Connection Timed Out"),
    OriginIsUnreachable(523,"Origin Is Unreachable"),
    ATimeoutOccurred(524,"A Timeout Occurred"),
    SSLHandshakeFailed(525,"SSL Handshake Failed"),
    InvalidSSLCertificate(526,"Invalid SSL Certificate"),
    RailgunListenertoOriginError(527,"Railgun Listener to Origin Error"),
    OriginDNSError(530,"Origin DNS Error"),
    NetworkReadTimeoutError(598,"Network Read Timeout Error");

    private final int _status;
    private final String _message;

    StatusCode(int status, String message) {
        this._status = status;
        this._message = message;
    }

    public int getStatus() {
        return _status;
    }

    public String getMessage() {
        return _message;
    }
}
