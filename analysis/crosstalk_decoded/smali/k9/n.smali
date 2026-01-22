.class public Lk9/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field protected static e:Lk9/n;


# instance fields
.field protected final a:Lk9/g;

.field protected final b:Lk9/o;

.field protected final c:Lk9/d;

.field protected final d:Lk9/p;


# direct methods
.method protected constructor <init>(Lk9/g;Lk9/o;Lk9/d;Lk9/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk9/n;->a:Lk9/g;

    iput-object p2, p0, Lk9/n;->b:Lk9/o;

    iput-object p3, p0, Lk9/n;->c:Lk9/d;

    iput-object p4, p0, Lk9/n;->d:Lk9/p;

    return-void
.end method

.method public static c()Lk9/n;
    .locals 5

    sget-object v0, Lk9/n;->e:Lk9/n;

    if-nez v0, :cond_0

    new-instance v0, Lk9/n;

    invoke-static {}, Lk9/g;->a()Lk9/g;

    move-result-object v1

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v2

    invoke-static {}, Lk9/d;->g()Lk9/d;

    move-result-object v3

    invoke-static {}, Lk9/p;->a()Lk9/p;

    move-result-object v4

    invoke-direct {v0, v1, v2, v3, v4}, Lk9/n;-><init>(Lk9/g;Lk9/o;Lk9/d;Lk9/p;)V

    sput-object v0, Lk9/n;->e:Lk9/n;

    :cond_0
    sget-object v0, Lk9/n;->e:Lk9/n;

    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/String;)Ljava/util/Calendar;
    .locals 1

    iget-object v0, p0, Lk9/n;->c:Lk9/d;

    invoke-virtual {v0, p1}, Lk9/d;->a(Ljava/lang/String;)Ljava/util/Calendar;

    move-result-object p1

    return-object p1
.end method

.method public b(Ljava/lang/String;)Ljava/util/TimeZone;
    .locals 1

    iget-object v0, p0, Lk9/n;->d:Lk9/p;

    invoke-virtual {v0, p1}, Lk9/p;->b(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object p1

    return-object p1
.end method

.method public d(Ljava/util/Calendar;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/util/Calendar;",
            ">(TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lk9/n;->c:Lk9/d;

    invoke-virtual {v0, p1}, Lk9/d;->d(Ljava/util/Calendar;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public e(Ljava/util/TimeZone;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/util/TimeZone;",
            ">(TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    iget-object v0, p0, Lk9/n;->d:Lk9/p;

    invoke-virtual {v0, p1}, Lk9/p;->c(Ljava/util/TimeZone;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
