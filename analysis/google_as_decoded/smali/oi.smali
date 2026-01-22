.class final Loi;
.super Logp;
.source "PG"

# interfaces
.implements Lofi;


# static fields
.field public static final a:Loi;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Loi;

    .line 2
    .line 3
    invoke-direct {v0}, Loi;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Loi;->a:Loi;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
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
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Logp;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object p0, Lohg;->a:Lohf;

    .line 2
    .line 3
    const/high16 v0, 0x7fff0000

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lohg;->b(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    const/high16 v0, 0x10000

    .line 10
    .line 11
    add-int/2addr p0, v0

    .line 12
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
    .line 17
    .line 18
.end method
