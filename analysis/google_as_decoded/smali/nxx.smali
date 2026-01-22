.class public final Lnxx;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final i:Lnzl;


# instance fields
.field public final a:Lnxv;

.field public b:J

.field public c:J

.field public d:J

.field public e:J

.field public f:J

.field public final g:Lnsk;

.field public volatile h:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lnzl;

    .line 2
    .line 3
    sget-object v1, Lnxv;->a:Lnxv;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lnzl;-><init>(Ljava/lang/Object;[B)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lnxx;->i:Lnzl;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lnxl;->j()Lnsk;

    move-result-object v0

    iput-object v0, p0, Lnxx;->g:Lnsk;

    .line 2
    sget-object v0, Lnxv;->a:Lnxv;

    iput-object v0, p0, Lnxx;->a:Lnxv;

    return-void
.end method

.method public constructor <init>(Lnxv;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lnxl;->j()Lnsk;

    move-result-object v0

    iput-object v0, p0, Lnxx;->g:Lnsk;

    iput-object p1, p0, Lnxx;->a:Lnxv;

    return-void
.end method
